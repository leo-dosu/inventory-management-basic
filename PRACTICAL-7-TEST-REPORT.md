\# PRACTICAL 7 TEST REPORT



\*\*Student Name:\*\* Awoniyi Nasrulahi  

\*\*Matric Number:\*\* F/ND/25/3210240  

\*\*Department:\*\* Computer Science  

\*\*Practical:\*\* 7  

\*\*Topic:\*\* Cross-Layer Integration (Backend, Web UI and Desktop Modules)



\## 1. Objective

To verify that product information entered or updated through the Inventory interface is correctly reflected in the POS Register through the application's integrated layers.



\## 2. Test Procedure

1\. Started the Spring Boot application.

2\. Opened the application at http://localhost:8082/.

3\. Navigated to Inventory.

4\. Selected Premium Arabica Roast Coffee.

5\. Updated its price from 2,450.00 to 2,500.00 while retaining its stock quantity.

6\. Opened POS Register and checked the displayed product price.

7\. Confirmed that POS Register displayed the updated price of 2,500.00.

8\. Restarted the application and confirmed that the price returned to 2,450.00 because the application uses an in-memory H2 database.



\## 3. Test Result

The cross-layer integration test was successful. The updated product price was reflected in POS Register before restarting the application.



The return to the original price after restart is consistent with the use of an in-memory database, whose data is not retained after application shutdown.



\## 4. Conclusion

The test confirmed that product information updated through Inventory was correctly reflected in POS Register. This demonstrates successful communication between the application layers during runtime.

