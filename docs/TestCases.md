# Test Cases

## Student Information System

### 1. Add Student

| Test Case | Input | Expected Result |
|---|---|---|
| Valid student | S001, John Doe, 20, 85.5, john@email.com | Student added successfully |
| Invalid age | Age = 0 | Age must be a positive number |
| Negative age | Age = -5 | Age must be a positive number |
| Invalid grade | Grade = 120 | Grade must be between 0 and 100 |
| Negative grade | Grade = -10 | Grade must be between 0 and 100 |
| Empty name | Blank name | Input cannot be empty |
| Duplicate ID | Existing Student ID | Student ID already exists |

### 2. View Students

| Test Case | Input | Expected Result |
|---|---|---|
| View records | Select option 2 | All student records are displayed |
| Empty list | View before adding students | No students found |
| Display details | View existing students | Student ID, name, age, grade, and contact are displayed correctly |

### 3. Search Student

| Test Case | Input | Expected Result |
|---|---|---|
| Search by ID | S001 | Matching student details are displayed |
| Search by name | John Doe | Matching student details are displayed |
| Invalid ID/name | Unknown student | Student not found |

### 4. Update Student

| Test Case | Input | Expected Result |
|---|---|---|
| Valid update | Existing ID and valid new details | Student updated successfully |
| Invalid age | Age = 0 | Age must be a positive number |
| Invalid grade | Grade = 150 | Grade must be between 0 and 100 |
| Invalid student ID | Unknown ID | Student not found |

### 5. Delete Student

| Test Case | Input | Expected Result |
|---|---|---|
| Valid deletion | Existing student ID | Student deleted successfully |
| Invalid deletion | Unknown student ID | Student not found |

### 6. Input Validation and Error Handling

| Test Case | Input | Expected Result |
|---|---|---|
| Invalid menu choice | Enter 9 | Invalid choice message |
| Text instead of menu number | Enter abc | Invalid input message |
| Empty input | Press Enter without entering text | Input cannot be empty |
| Non-numeric age | Enter abc | Invalid input message |
| Non-numeric grade | Enter abc | Invalid input message |

### 7. Exit

| Test Case | Input | Expected Result |
|---|---|---|
| Exit application | Select option 6 | Thank you message is displayed and application closes |

### 8. Testing Notes

- These test cases describe the expected behavior of the application.
- Mark a test as Passed only after checking its actual output.
- Mark a test as Failed if the actual output does not match the expected result.
- Student age must be greater than zero.
- Student grade must be between 0 and 100.
- Student IDs must be unique.
- Student records are stored temporarily in an ArrayList and are cleared when the application closes.
- CSV file storage and permanent database storage are not implemented in this version.