import cmd
import requests
import json
# from rich.console import Console
# from rich.json import JSON
# from rich.table import Table
from prettytable import PrettyTable

# console = Console()

# def display_table(data):
#     dictionary = json.loads(value[0])
#     headers = []
#     values = []
#     for key in dictionary:
#         head = key
#         value = ""
#         if type(dictionary[key]) == type({}):
#             for key2 in dictionary[key]:
#                 head += "/" + key2
#                 value = dictionary[key][key2]
#                 headers.append(head)
#                 values.append(value)

#         else:
#             value = dictionary[key]
#             headers.append(head)
#             values.append(value)

#     print(headers)
#     print(values)
#     myTable = PrettyTable(headers)

#     myTable.add_row(values)
#     print(myTable)

    # table = Table(title="Server Data")
    # table.add_column("Key", style="cyan", no_wrap=True)
    # table.add_column("Value", style="magenta")

    # for key, value in data.items():
    #     table.add_row(key, str(value))

    # console.print(table)

class InteractiveClient(cmd.Cmd):
    intro = "Welcome to the Hall of Fame FIT interactive client. Type 'help' or '?' to list commands.\n"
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
        """Create a new user"""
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
                print(f"Server response: {response.json()}")
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    def do_add_quote(self, arg):
        """Add a quote to Hall of Fame FIT"""
        if not self.current_user:
            print("Error: Switch to a user context before adding a quote.")
            return
        user = self.current_user
        
        content = input("Enter your legendary quote: ").strip()
        if not content:
            print("Error: Quote cannot be empty.")
            return

        author = input("Enter author (optional): ").strip()
        lecture = int(input("Enter lecture ID (optional): ").strip())
        # if lecture and not lecture.isdigit:
        #     print("Error: Please provide a valid ID (numeric)")
        try:
            response = requests.post(f"{self.server_url}/quotes", json = {
                "content": content,
                "author": author,
                "addedById": user,
                "happenedOnId": lecture
            })
            if response.ok:
                print("Quote added succeddfully!")
                print(f"Server response: {response.json()}")
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")
        

    def do_get_user(self, arg):
        """Get user by id: get_user <user_id>"""
        if not arg.strip().isdigit():
            print("Error: Please provide a valid user ID (numeric).")
            return
        user_id = int(arg.strip())
        try:
            response = requests.get(f"{self.server_url}/users/{user_id}")
            if response.ok:
                print(json.dumps(response.json(), indent=4, sort_keys=True))
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")
    
    def do_get_all_users(self, arg):
        """List all users: get_all_users"""
        try:
            response = requests.get(f"{self.server_url}/users")
            if response.ok:
                # print(json.dumps(response.json(), indent=4, sort_keys=True))
                json = response.json()
                for u in json:
                    print(u)
                    # for key in u:
                    #     print(f"{key}: {u[key]}")
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    def do_exit(self, arg):
        """Exit the user context or exit the client"""
        if self.current_user:
            self.current_user = None
            self.update_prompt()
            print("Switched to no user context") #todo weird text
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
