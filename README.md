# Quackstagram2.0
This is a new version of the Quackstagram social media platform with SQL backend.

# SQL Integration Overview

The SQL integration in this project is handled across several key classes, each responsible for different aspects of data interaction with the `quakstagram` database:

- **`SignInController`**: Manages authentication logic, including verifying user credentials against the database.
- **`UserCredentialHandler`**: Handles database queries related to user registration.
- **`PostManager`**: Responsible for fetching posts in the SQL database, including captions and likes.
- **`CurrentUserData`**: Retrieves and stores current user data from the database after sign-in.
- **`User`**: Represents user objects and loads user-specific data from the database like bio and password.
- **`SearchPanel`**: Executes database queries for searching users.
- **`NotificationsUI`**: Displays notifications about likes retrieved from the SQL database.
- **`UserRelationshipManager`**: Manages follow/unfollow actions and queries related to user relationships.

Each class contains dedicated methods that execute SQL queries using `PreparedStatement` or similar mechanisms to ensure safe and efficient data access. For specific queries and logic, refer to the method-level comments within each class.

## Authors

- **Leah Goldin** - Main developer.
- **Irina Vilcu** - Main developer.
- **Elizabeth Putnina** - past developer (worked on the previous version of the app).
- **Klara Jurčiš** - past developer (worked on the previous version of the app).
- **Anna KAlamanczhelyi** - past developer (worked on the previous version of the app).