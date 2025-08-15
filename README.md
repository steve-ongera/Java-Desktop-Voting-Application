# Java Desktop Voting Application

A simple desktop voting system built with Java Swing that provides user authentication and voter data management functionality.

## Features

- **User Authentication**: Secure login system with username/password validation
- **Dashboard Interface**: Clean tabular view of voter information
- **Voter Management**: Display of voter details including ID, name, age, and eligibility status
- **Responsive GUI**: Built with Java Swing for cross-platform compatibility

## Screenshots

### Login Window
- Simple and intuitive login interface
- Username and password fields with validation
- Exit option available

### Dashboard
- Tabular display of voter information
- Columns: Voter ID, Name, Age, Eligibility Status
- Scrollable interface for larger datasets

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- Java Runtime Environment (JRE) for execution

## Installation & Setup

1. **Clone or download the source code**
   ```bash
   # Save the code as VotingApp.java
   ```

2. **Compile the application**
   ```bash
   javac VotingApp.java
   ```

3. **Run the application**
   ```bash
   java VotingApp
   ```

## Usage

### Login Credentials
- **Username**: `admin`
- **Password**: `1234`

### Navigation
1. Launch the application
2. Enter the login credentials
3. Click "Login" to access the dashboard
4. View voter information in the table format
5. Use "Exit" button to close the application

## Application Structure

```
VotingApp.java
├── VotingApp (Main Class)
├── LoginFrame (Authentication Window)
└── DashboardFrame (Voter Data Display)
```

### Classes Overview

- **`VotingApp`**: Main class that launches the application
- **`LoginFrame`**: Handles user authentication with hardcoded credentials
- **`DashboardFrame`**: Displays voter data in a JTable component

## Sample Data

The application comes with pre-populated voter data:

| Voter ID | Name        | Age | Eligible |
|----------|-------------|-----|----------|
| 001      | John Doe    | 22  | Yes      |
| 002      | Mary Jane   | 17  | No       |
| 003      | Paul Smith  | 30  | Yes      |
| 004      | Lucy Wangui | 19  | Yes      |

## Technical Details

- **Framework**: Java Swing
- **Layout Managers**: GridLayout, BorderLayout
- **Components Used**: JFrame, JTable, JTextField, JPasswordField, JButton
- **Authentication**: Hardcoded credentials (development only)

## Future Enhancements

- [ ] Database integration for persistent data storage
- [ ] Advanced user roles and permissions
- [ ] Actual voting functionality
- [ ] Data import/export capabilities
- [ ] Enhanced security with encrypted passwords
- [ ] Voter registration module
- [ ] Real-time data updates
- [ ] Reporting and analytics features

## Security Note

⚠️ **Important**: This application uses hardcoded credentials for demonstration purposes only. For production use, implement proper authentication with encrypted password storage and database integration.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is open source and available under the [MIT License](LICENSE).

## Support

For questions or issues, please create an issue in the repository or contact the development team.

---

**Version**: 1.0  
**Last Updated**: August 2025  
**Compatibility**: Java 8+