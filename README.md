# Module03-Assessment-SolarFarm
Student Facing Assessment for the Java Async Program

# Solar Farm Management Application

## App Description

The Solar Farm Management application is a tool designed to manage solar panels efficiently.

It allows users to:

* View panels by section of the farm.
* Add new panels with specific configurations.
* Update panel details when changes occur.
* Remove panels that are decommissioned or replaced.

This application is intended for users who need to track and maintain panels, ensuring that installation, material, and tracking information is up to date.

## **Functionality Guide**

### 1. Display Panels by Section

   **Inputs:** User selects a section from a predefined list (Main, Upper Hill, Lower Hill).

   **Validation:** Only sections from the list can be chosen; invalid input prompts the user again.

   **Output:** A table listing all panels in the selected section with fields:
   _ID | Section | Row | Column | Year | Material | Tracking_


   **Failure:** If no panels exist in the section, a message appears:
   "No Panels Found."

### 2. Add Panel

   **Inputs:**
1. Section (from predefined list)
2. Row (1–250)
3. Column (1–250)
4. Installation Year (must be <= current year)
5. Material (e.g., MONO, POLY, THINFILM)
6. Tracking (true or false)


   **Validation:**

*    Numeric fields must be in range.
*    Material and section must be valid choices.

   **Output:** "Panel Added Successfully." along with the panel details.

   **Failure:** Lists all errors, e.g., "Error: Row must be 1-250."

### 3. Update Panel

   **Inputs:**
1. Section to filter panels
2. Panel ID to select which panel to update
3. Updated values for each field (Row, Column, Year, Material, Tracking)
4. 
   **Validation:**
  * Panel ID must exist in the selected section
  *  Numeric fields must be in valid ranges
  *  Material and section must be valid choices

  **Output:** "Panel Updated Successfully." followed by the updated panel information

  **Failure:**
    "Invalid panel ID." if the ID doesn’t exist
    Lists validation errors if any field is invalid

### 4. Remove Panel

   **Inputs:**
   Section to filter panels
   Panel ID to delete

   **Validation:**
   Panel ID must exist in the selected section

   **Output:** "Panel Deleted Successfully."


   **Failure:** "Panel not found."
