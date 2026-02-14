Asset Tracking and Monitoring System is a web-based application used to manage organizational assets efficiently.
It allows administrators to add, view, and monitor asset records such as asset name, code, purchase date, condition, and department.
The system is built using Java, JSP, Servlets, and Oracle Database following MVC architecture.
It ensures validation, unique asset ID generation, and prevents duplicate asset entries.
This application helps organizations maintain accurate asset records and improve asset management.

Output:
<img width="940" height="361" alt="image" src="https://github.com/user-attachments/assets/f15b1f19-60b8-4e2b-b5d8-51df48f7c88c" />
<img width="940" height="532" alt="image" src="https://github.com/user-attachments/assets/afde80c5-8b3c-47e0-841a-e9ecfd5fc412" />
<img width="940" height="273" alt="image" src="https://github.com/user-attachments/assets/04688617-d19f-46af-83f5-004161241507" />
<img width="940" height="529" alt="image" src="https://github.com/user-attachments/assets/1b676ac2-ee3d-4f64-8b3f-fbc2f0d12944" />
<img width="940" height="420" alt="image" src="https://github.com/user-attachments/assets/03c7c432-ab03-4aab-b97c-614f4ff3406e" />
<img width="940" height="435" alt="image" src="https://github.com/user-attachments/assets/d7f40a30-87e1-4e1f-a6ad-e0031ec2d4ac" />
<img width="940" height="324" alt="image" src="https://github.com/user-attachments/assets/4a348f1e-3d7e-4797-bc3d-7258c4402e08" />
<img width="898" height="510" alt="image" src="https://github.com/user-attachments/assets/6155e9e8-20ce-46ea-a1ff-48a2c0e311ab" />
<img width="940" height="275" alt="image" src="https://github.com/user-attachments/assets/6a91b2b9-bce2-4fc0-a992-54092281153c" />
<img width="940" height="378" alt="image" src="https://github.com/user-attachments/assets/3d374b1a-a316-4a24-9fdf-306f9d8a76ff" />
<img width="940" height="390" alt="image" src="https://github.com/user-attachments/assets/b13a48bc-bd0b-4107-9c7b-fa18bfbe2fc3" />
<img width="940" height="398" alt="image" src="https://github.com/user-attachments/assets/0c129780-2ffd-44a1-9c36-b72578d618a7" />
<img width="940" height="406" alt="image" src="https://github.com/user-attachments/assets/c24e8c76-4836-4141-a0c9-598286929f54" />
<img width="940" height="1221" alt="image" src="https://github.com/user-attachments/assets/8509164d-2ceb-4258-8ca7-319951c759a2" />
<img width="940" height="302" alt="image" src="https://github.com/user-attachments/assets/020a4505-53b8-4614-8576-5944b43a96c9" />
<img width="940" height="204" alt="image" src="https://github.com/user-attachments/assets/07d47988-ec26-4106-889b-482c31491117" />

Query:
CREATE TABLE ASSET_TB (
    ASSETID VARCHAR2(12 BYTE) PRIMARY KEY,
    ASSETNAME VARCHAR2(60 BYTE) NOT NULL,
    ASSETCODE VARCHAR2(30 BYTE) NOT NULL,
    PURCHASEDATE DATE NOT NULL,
    CONDITION VARCHAR2(20 BYTE) NOT NULL,
    DEPARTMENT VARCHAR2(50 BYTE) NOT NULL,
    REMARKS VARCHAR2(100 BYTE)
);
CREATE SEQUENCE ASSET_SEQ
START WITH 10
MAXVALUE 99
INCREMENT BY 1;
SELECT ASSET_SEQ.NEXTVAL 
FROM DUAL;









