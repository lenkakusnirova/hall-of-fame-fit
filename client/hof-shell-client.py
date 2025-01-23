import cmd
import requests
import json
from prettytable import PrettyTable

def display_users_table(json):
    if not json:
        print("There are no users")
        return
    table = PrettyTable(["id_user", "username"])
    table.align = "l"
    for user in json:
        table.add_row([user['id'], user['username']])
    print(table)

def display_quotes_table(json):
    if not json:
        print("There are no quotes")
        return
    table = PrettyTable(["id_quote", "quote", "author"])
    table.align = "l"
    for quote in json:
        id = quote['id']
        content = quote['content']
        author = quote['author'] if quote['author'] is not None else '-'
        table.add_row([id, content, author])
    print(table)

def display_user(json):
    print(f"ID: {json['id']}")
    print(f"Username: {json['username']}")

def display_user_details(user_json, added_q_json, liked_q_json):
    display_user(user_json)
    print(f"\nAdded quotes:")
    display_quotes_table(added_q_json)
    print(f"\nLiked quotes:")
    display_quotes_table(liked_q_json)

def display_quote(json):
    print(f"ID: {json['id']}")
    print(f"Quote: {json['content']}")
    author = json['author'] if json['author'] is not None else '-'
    print(f"Author: {author}")

def display_quote_details(quote_json, added_by_json, liked_by_json, happened_on_json):
    display_quote(quote_json)
    if happened_on_json:
        print(f"Happened on lecture: {happened_on_json['subject']} (ID: {happened_on_json['id']})")
    else:
        print(f"Happened on lecture: -")
    print(f"Added by user: {added_by_json['username']} (ID: {added_by_json['id']})")
    print(f"\nLiked by users:")
    display_users_table(liked_by_json)

def display_lectures_table(json):
    if not json:
        print("There are no lecures")
        return
    table = PrettyTable(["id_lecture", "subject", "date"])
    table.align = "l"
    for lecture in json:
        table.add_row([lecture['id'], lecture['subject'], lecture['date']])
    print(table)

def display_lecture(json):
    print(f"ID: {json['id']}")
    print(f"Subject: {json['subject']}")
    print(f"Date: {json['date']}")

def display_lecture_details(lecture_json, quotes_json):
    display_lecture(lecture_json)
    print(f"\nQuotes from this lecture:")
    display_quotes_table(quotes_json)


class InteractiveClient(cmd.Cmd):
    intro = "Welcome to the Hall of Fame FIT interactive client.\nType 'help' or '?' to list commands.\n"
    prompt = "(client) "

    def __init__(self, server_url):
        super().__init__()
        self.server_url = server_url
        self.current_user = None

    def update_prompt(self):
        """Update the prompt to include the current user's username."""
        if self.current_user:
            self.prompt = f"({self.current_user['username']}) "
        else:
            self.prompt = "(client) "

    # -------------------------------------------------------------------------------------------------------------------------------------------
    # USER

    def do_switch_user(self, arg):
        """Switch to a different user: switch_user <user_id>"""
        if not arg.strip().isdigit():
            print("Error: Please provide a valid user ID (numeric).")
            return
        user_id = int(arg.strip())
        try:
            response = requests.get(f"{self.server_url}/users/{user_id}")
            if response.ok:
                self.current_user = response.json()
                self.update_prompt()
                print(f"Switched to user: {self.current_user['username']} (ID: {self.current_user['id']})")
            else:
                print(f"Error: User with ID {user_id} not found. ({response.status_code})")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    def do_create_user(self, arg):
        """Create a new user: create_user"""
        username = input("Enter a username: ").strip()
        if not username:
            print("Error: Username cannot be empty.")
            return
        try:
            response = requests.post(f"{self.server_url}/users", json={
                "username": username
            })
            if response.ok:
                print("User created successfully!")
                display_user(response.json())
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    def do_delete_user(self, arg):
        """Delete current user's account: delete_user"""
        if not self.current_user:
            print("Error: You need to first switch to a user context.")
            return
        user_id = self.current_user['id']
        username = self.current_user['username']

        confirmation = input(f"Are you sure you want to delete user {username} with ID {user_id} and all their added quotes?\nType 'yes' to confirm: ").strip().lower()
        if confirmation != "yes":
            print("Action canceled. User not deleted.")
            return

        try:
            response = requests.delete(f"{self.server_url}/users/{user_id}")
            if response.ok:
                print("User account deleted successfully!")
                self.current_user = None
                self.update_prompt()
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")        

    def do_get_user(self, arg):
        """Display user details: get_user <user_id>"""
        if not arg.strip().isdigit():
            print("Error: Please provide a valid user ID (numeric).")
            return
        user_id = int(arg.strip())
        try:
            response = requests.get(f"{self.server_url}/users/{user_id}")
            if not response.ok:
                print(f"Error from server: {response.status_code} - {response.text}")
            user_json = response.json()
            response = requests.get(f"{self.server_url}/users/{user_id}/added-quotes")
            if not response.ok:
                print(f"Error from server: {response.status_code} - {response.text}")
            added_q_json = response.json()
            response = requests.get(f"{self.server_url}/users/{user_id}/liked-quotes")
            if not response.ok:
                print(f"Error from server: {response.status_code} - {response.text}")
            liked_q_json = response.json()
            display_user_details(user_json, added_q_json, liked_q_json)
        except Exception as e:
            print(f"Failed to connect to the server: {e}")
    
    def do_get_all_users(self, arg):
        """List all users: get_all_users"""
        try:
            response = requests.get(f"{self.server_url}/users")
            if response.ok:
                display_users_table(response.json())
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    def do_update_user(self, arg):
        """Update current user: update_user"""
        if not self.current_user:
            print("Error: You need to first switch to a user context.")
            return
        user_id = self.current_user['id']
        username = input("Enter new username (empty for no changes): ").strip()
        if not username:
            print("No changes were made.")
            return
        try:
            response = requests.put(f"{self.server_url}/users/{user_id}", json={
                "username": username
            })
            if response.ok:
                print("User updated successfully!")
                display_user(response.json())
                self.current_user = response.json()
                self.update_prompt()
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    # -------------------------------------------------------------------------------------------------------------------------------------------
    # QUOTE

    def do_get_quote(self, arg):
        """Display quote details: get_quote <quote_id>"""
        if not arg.strip().isdigit():
            print("Error: Please provide a valid quote ID (numeric).")
            return
        quote_id = int(arg.strip())
        try:
            response = requests.get(f"{self.server_url}/quotes/{quote_id}")
            if not response.ok:
                print(f"Error from server: {response.status_code} - {response.text}")
                return
            quote_json = response.json()

            added_by_id = quote_json['addedById']
            response = requests.get(f"{self.server_url}/users/{added_by_id}")
            if not response.ok:
                print(f"Error from server: {response.status_code} - {response.text}")
                return
            added_by_json = response.json()

            response = requests.get(f"{self.server_url}/quotes/{quote_id}/liked-by")
            if not response.ok:
                print(f"Error from server: {response.status_code} - {response.text}")
                return
            liked_by_json = response.json()

            happened_on_id = quote_json['happenedOnId']
            if happened_on_id:
                response = requests.get(f"{self.server_url}/lectures/{happened_on_id}")
                if not response.ok:
                    print(f"Error from server: {response.status_code} - {response.text}")
                    return
                happened_on_json = response.json()
            else:
                happened_on_json = None

            display_quote_details(quote_json, added_by_json, liked_by_json, happened_on_json)
        except Exception as e:
            print(f"Failed to connect to the server: {e}")


    def do_get_all_quotes(self, arg):
        """List all quotes. Optionally order by likes: get_all_quotes [-l | --likes]"""
        args = arg.strip().split()
        order_by_likes = False
        if "-l" in args or "--likes" in args:
            order_by_likes = True
        url = f"{self.server_url}/quotes"
        if order_by_likes:
            url += "/order-by-likes"
        try:
            response = requests.get(url)
            if response.ok:
                display_quotes_table(response.json())
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    def do_get_added_quotes(self, arg):
        """List all quotes added by current user: get_added_quotes"""
        if not self.current_user:
            print("Error: You need to first switch to a user context.")
            return
        user_id = self.current_user['id']
        username = self.current_user['username']
        try:
            response = requests.get(f"{self.server_url}/users/{user_id}/added-quotes")
            if response.ok:
                print(f"Quotes added by {username}:")
                display_quotes_table(response.json())
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    def do_get_liked_quotes(self, arg):
        """List all quotes liked by current user: get_liked_quotes"""
        if not self.current_user:
            print("Error: You need to first switch to a user context.")
            return
        user_id = self.current_user['id']
        username = self.current_user['username']
        try:
            response = requests.get(f"{self.server_url}/users/{user_id}/liked-quotes")
            if response.ok:
                print(f"Quotes liked by {username}")
                display_quotes_table(response.json())
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")
    
    def do_create_quote(self, arg):
        """Add a quote to Hall of Fame FIT: create_quote"""
        if not self.current_user:
            print("Error: You need to first switch to a user context.")
            return
        user_id = self.current_user['id']
        
        content = input("Enter your legendary quote: ").strip()
        if not content:
            print("Error: Quote cannot be empty.")
            return
        author = input("Enter author (optional): ").strip()
        if not author:
            author = None
        lecture_id = input("Enter lecture ID (optional): ").strip()
        if lecture_id and not lecture_id.isdigit():
            print("Error: Please provide a valid lecture ID (numeric).")
            return

        try:
            response = requests.post(f"{self.server_url}/quotes", json = {
                "content": content,
                "author": author,
                "addedById": user_id,
                "happenedOnId": lecture_id
            })
            if response.ok:
                print("Quote added successfully!")
                display_quote(response.json())
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    def do_delete_quote(self, arg):
        """Delete quote with given ID: delete_quote <quote_id>"""

        if not arg.strip().isdigit():
            print("Error: Please provide a valid quote ID (numeric).")
            return
        quote_id = int(arg.strip())

        confirmation = input(f"Are you sure you want to delete quote with ID {quote_id}?\nType 'yes' to confirm: ").strip().lower()
        if confirmation != "yes":
            print("Action canceled. User not deleted.")
            return

        try:
            response = requests.delete(f"{self.server_url}/quotes/{quote_id}")
            if response.ok:
                print("Quote deleted successfully!")
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    def do_like(self, arg):
        """Like a quote with given ID: like <quote_id>"""

        if not arg.strip().isdigit():
            print("Error: Please provide a valid quote ID (numeric).")
            return
        quote_id = int(arg.strip())

        if not self.current_user:
            print("Error: You need to first switch to a user context.")
            return
        user_id = self.current_user['id']

        try:
            response = requests.post(f"{self.server_url}/quotes/{quote_id}/liked-by/{user_id}")
            if response.ok:
                print("Quote liked successfully!")
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    def do_unlike(self, arg):
        """Unlike a quote with given ID: unlike <quote_id>"""

        if not arg.strip().isdigit():
            print("Error: Please provide a valid quote ID (numeric).")
            return
        quote_id = int(arg.strip())

        if not self.current_user:
            print("Error: You need to first switch to a user context.")
            return
        user_id = self.current_user['id']

        try:
            response = requests.delete(f"{self.server_url}/quotes/{quote_id}/liked-by/{user_id}")
            if response.ok:
                print("Quote unliked successfully!")
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    def do_update_quote(self, arg):
        """Update quote with given ID: update_quote <quote_id>"""
        if not arg.strip().isdigit():
            print("Error: Please provide a valid quote ID (numeric).")
            return
        quote_id = int(arg.strip())

        try:
            response = requests.get(f"{self.server_url}/quotes/{quote_id}")
            if not response.ok:
                print(f"Error from server: {response.status_code} - {response.text}")
                return
            old_quote_json = response.json()
        except Exception as e:
            print(f"Failed to connect to the server: {e}")
        
        content = input("Enter updated quote (empty for no changes): ").strip()
        if not content:
            content = old_quote_json['content']
        author = input("Enter updated author (empty for no changes, 'None' for no author): ").strip()
        if not author:
            author = old_quote_json['author']
        if author == 'None':
            author = None
        lecture_id = input("Enter updated lecture ID (empty for no changes, 'None' for no lecture): ").strip()
        if not lecture_id:
            lecture_id = old_quote_json['happenedOnId']
        if lecture_id == 'None':
            lecture_id = None
        elif lecture_id and not lecture_id.isdigit():
            print("Error: Please provide a valid lecture ID (numeric).")
            return

        try:
            response = requests.put(f"{self.server_url}/quotes/{quote_id}", json = {
                "content": content,
                "author": author,
                "addedById": old_quote_json['addedById'],
                "happenedOnId": lecture_id
            })
            if response.ok:
                print("Quote updated successfully!")
                display_quote(response.json())
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")


    # -------------------------------------------------------------------------------------------------------------------------------------------
    # LECTURE

    def do_get_all_lectures(self, arg):
        """List all lectures: get_all_lectures"""
        try:
            response = requests.get(f"{self.server_url}/lectures")
            if response.ok:
                display_lectures_table(response.json())
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    def do_get_lecture(self, arg):
        """Display lecture details: get_lectures <lecture_id>"""
        if not arg.strip().isdigit():
            print("Error: Please provide a valid lecture ID (numeric).")
            return
        lecture_id = int(arg.strip())

        try:
            response = requests.get(f"{self.server_url}/lectures/{lecture_id}")
            if not response.ok:
                print(f"Error from server: {response.status_code} - {response.text}")
            lecture_json = response.json()

            response = requests.get(f"{self.server_url}/lectures/{lecture_id}/quotes")
            if not response.ok:
                print(f"Error from server: {response.status_code} - {response.text}")
            quotes_json = response.json()

            display_lecture_details(lecture_json, quotes_json)
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    def do_create_lecture(self, arg):
        """Create a new lecture: create_lecture"""
        subject = input("Enter subject: ").strip()
        if not subject:
            print("Error: Subject cannot be empty.")
            return
        date = input("Enter date (dd-MM-yyyy): ")
        try:
            response = requests.post(f"{self.server_url}/lectures", json={
                "subject": subject,
                "date": date
            })
            if response.ok:
                print("Lecture created successfully!")
                display_lecture(response.json())
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")


    def do_delete_lecture(self, arg):
        """Delete lecture with given ID: delete_lecture <lecture_id>"""
        if not arg.strip().isdigit():
            print("Error: Please provide a valid lecture ID (numeric).")
            return
        lecture_id = int(arg.strip())

        confirmation = input(f"Are you sure you want to delete lecture with ID {lecture_id}?\nType 'yes' to confirm: ").strip().lower()
        if confirmation != "yes":
            print("Action canceled. User not deleted.")
            return

        try:
            response = requests.delete(f"{self.server_url}/lectures/{lecture_id}")
            if response.ok:
                print("Lecture deleted successfully!")
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    def do_update_lecture(self, arg):
        """Update lecture with given ID: update_lecture <lecture_id>"""
        if not arg.strip().isdigit():
            print("Error: Please provide a valid lecture ID (numeric).")
            return
        lecture_id = int(arg.strip())

        try:
            response = requests.get(f"{self.server_url}/lectures/{lecture_id}")
            if not response.ok:
                print(f"Error from server: {response.status_code} - {response.text}")
            old_lecture_json = response.json()
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

        subject = input("Enter updated subject (empty for no changes): ").strip()
        if not subject:
            subject = old_lecture_json['subject']
        date = input("Enter date (dd-MM-yyyy) (empty for no changes): ")
        if not date:
            date = old_lecture_json['date']
        try:
            response = requests.put(f"{self.server_url}/lectures/{lecture_id}", json={
                "subject": subject,
                "date": date
            })
            if response.ok:
                print("Lecture updated successfully!")
                display_lecture(response.json())
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    # -------------------------------------------------------------------------------------------------------------------------------------------

    def do_exit(self, arg):
        """Exit the user context or exit the client: exit"""
        if self.current_user:
            self.current_user = None
            self.update_prompt()
            print("Switched to no user context.")
        else:
            print("Exiting client. Goodbye!")
            return True

    def do_EOF(self, arg):
        """Exit the client using Ctrl+D"""
        print("Exiting client. Goodbye!")
        return True

if __name__ == "__main__":
    server_url = "http://localhost:8080"
    client = InteractiveClient(server_url)
    client.cmdloop()
