import cmd
import requests

class InteractiveClient(cmd.Cmd):
    intro = "Welcome to the Hall of Fame FIT interactive client. Type 'help' or '?' to list commands.\n"
    prompt = "(hall-of-fame-fit) "

    def __init__(self, server_url):
        super().__init__()
        self.server_url = server_url

    def do_send(self, arg):
        """Send data to the server: send <data>"""
        if not arg.strip():
            print("Error: No data provided.")
            return
        try:
            response = requests.post(f"{self.server_url}/send", json={"data": arg})
            if response.ok:
                print(f"Server response: {response.json()}")
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    def do_getAllUsers(self, arg):
        """Get data from the server: get"""
        try:
            response = requests.get(f"{self.server_url}/users")
            if response.ok:
                print(f"Server response: {response.json()}")
            else:
                print(f"Error from server: {response.status_code} - {response.text}")
        except Exception as e:
            print(f"Failed to connect to the server: {e}")

    def do_exit(self, arg):
        """Exit the client"""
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
