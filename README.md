# Lab Assignment: Inheritance and Polymorphism in Java

## **PART 1: INHERITANCE**

# **1. Problem Statement**

A hospital needs a system to manage the medical equipment used across its departments. The hospital uses equipment such as patient monitors and diagnostic scanners. All equipment has common information, including an equipment identification number, name, manufacturer, and purchase price. However, different equipment categories require additional information.

Develop a **Hospital Equipment Management System** using inheritance to organise shared equipment information and category-specific details.

## **2. System Requirements**

### **Stage A: Base Class**

Create a class named `MedicalEquipment`.

**Private fields:**

- `equipmentId` (String): Unique equipment identification number.
- `equipmentName` (String): Name of the equipment.
- `manufacturer` (String): Equipment manufacturer.
- `purchasePrice` (double): Original purchase price.

**Constructor:**

- A four-argument constructor to initialize all fields.
- Ensure that the purchase price is greater than zero.

**Methods:**

- Getters for all private fields.
- `displayEquipmentDetails()`: Displays the general equipment information.
- `calculateDepreciatedValue(int years)`: Calculates the equipment's depreciated value using a depreciation rate of 10% per year.

**GitHub Commit:** Commit and push your completed `MedicalEquipment` class.

### **Stage B: Subclasses and Inheritance**

Create the following subclasses:

**1. PatientMonitor (Subclass of MedicalEquipment)**

Additional private fields:

- `numberOfChannels` (int): Number of monitoring channels.
- `portable` (boolean): Indicates whether the monitor is portable.

Requirements:

- Create a constructor that initializes all fields, including inherited fields.
- Override `displayEquipmentDetails()` to include the number of channels and portability status.

**2. DiagnosticScanner (Subclass of MedicalEquipment)**

Additional private fields:

- `scanningType` (String): Type of scanning technology used.
- `maximumScanDuration` (int): Maximum scan duration in minutes.

Requirements:

- Create a constructor that initializes all fields, including inherited fields.
- Override `displayEquipmentDetails()` to include the scanning type and maximum scan duration.

**GitHub Commit:** Commit and push both subclasses after implementing their inheritance relationships.

### **Stage C: Main Class and Testing**

Create a main class named `HospitalEquipmentApp`.

Perform the following operations:

1. Create at least two patient monitors and two diagnostic scanners.
2. Display the details of all equipment.
3. Calculate the depreciated value of each equipment item after three years.
4. Calculate and display the total original purchase value of all equipment.
5. Test the depreciation calculation with zero years and ensure invalid year values are handled appropriately.

**GitHub Commit:** Commit and push the main class and all completed testing.

## **PART 2: POLYMORPHISM**

# **1. Problem Statement**

A hospital's finance department needs a system to calculate service charges for different medical procedures. Some procedures require laboratory tests, while others involve imaging or specialist consultations. Each procedure has a different pricing structure.

Develop a **Hospital Medical Service Billing System** that uses polymorphism to calculate the charges for different medical services.

## **2. System Requirements**

### **Stage A: Base or Abstract Class**

Create an abstract class named `MedicalService`.

**Protected fields:**

- `serviceCode` (String): Unique service code.
- `patientName` (String): Name of the patient.
- `serviceDate` (String): Date the service was provided.

**Constructor:**

\- A three-argument constructor to initialize all fields.

**Methods:**

- `calculateCharge()`: An abstract method that returns the total service charge.
- `displayServiceDetails()`: Displays the service code, patient name, and service date.

**GitHub Commit:** Commit and push the completed `MedicalService` class.

### **Stage B: Polymorphic Implementations**

Create the following subclasses:

**1. LaboratoryService**

Additional fields:

- `numberOfTests` (int): Number of laboratory tests performed.
- `costPerTest` (double): Cost of each test.

Requirements:

\- Override `calculateCharge()` to return the number of tests multiplied by the cost per test.

**2. ImagingService**

Additional fields:

- `scanType` (String): Type of scan performed.
- `baseCharge` (double): Base charge for the imaging service.
- `contrastFee` (double): Additional fee for contrast materials.

Requirements:

\- Override `calculateCharge()` to return the base charge plus the contrast fee.

**3. ConsultationService**

Additional fields:

- `consultationType` (String): Type of consultation.
- `consultationFee` (double): Standard consultation fee.
- `specialistFee` (double): Additional specialist charge.

Requirements:

\- Override `calculateCharge()` to return the consultation fee plus the specialist fee.

**GitHub Commit:** Commit and push all three medical service subclasses.

### **Stage C: Main Class and Testing**

Create a class named `HospitalBillingManager`.

**Requirements:**

- Create a collection of `MedicalService` objects.
- Add at least two laboratory services, two imaging services, and two consultation services.
- Display the details of all services.
- Calculate and display the charge for each service using the overridden `calculateCharge()` method.
- Calculate and display the total amount payable for all services.
- Identify and display the most expensive service.

**GitHub Commit:** Commit and push the `HospitalBillingManager` class and completed testing.

# **3. Submission Requirements**

Push your complete source code to your assigned GitHub repository before the submission deadline. Ensure all required files are committed and pushed successfully.

Once the deadline passes, access to the submission repository will be restricted, and you will no longer be able to push or submit changes. Late submissions will not be accepted.

# **4. Academic Integrity**

### **AI Usage Prohibition**

Do not use AI tools to generate, write, or complete this lab. Violating this rule will attract heavy penalties that will directly affect your assignment mark.

### **Plagiarism**

Do not copy code from other students, online sources, or previously submitted assignments. Plagiarism will attract heavy penalties that will directly affect your assignment mark.

### **Code Defence**

You must understand and be able to explain every part of your submitted code. You may be required to demonstrate your application and answer questions about your implementation. Inability to adequately explain your code may trigger penalties on your assignment mark.
