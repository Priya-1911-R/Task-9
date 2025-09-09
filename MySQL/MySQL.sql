use jfsd;

//create a table
create table employee(empno  integer,
	ename varchar(50),job varchar(50),mgr integer,hiredate date,sal float,comm FLOAT(30),deptno integer);
// insert a table        
insert into employee values(8369,'SMITH','CLERK',8902,'1990-12-18',800,NULL,20);
insert into employee values(8499,'ANYA','SALESMAN',8698,'1991-02-20',1600,300,30);
insert into employee values(8521,'SETH','SALESMAN',8698,'1991-02-22',1250,500,30);
insert into employee values(8566,'MAHADEVAN','MANAGER',8839,'1991-04-02',2985,NULL,20);
insert into employee values(8654,'MOMIN','SALESMAN',8698,'1991-09-28',1250,1400,30);
insert into employee values(8698,'BINA','MANAGER',8839,'1991-05-01',2850,NULL,30);
insert into employee values(8882,'SHIVANSH','MANAGER',8839,'1991-06-09',2450,NULL,10);
insert into employee values(8888,'SCOTT','ANALYST',8566,'1992-12-09',3000,NULL,20);
insert into employee values(8839,'AMIR','PRESIDENT',NULL,'1991-11-18',5000,NULL,10);
insert into employee values(8844,'KULDEEP','SALESMAN',8698,'1991-09-08',1500,0,30);

select ename,sal from employee where sal >=2200;

select *from employee where comm is null or comm=0;

select ename ,sal from employee where sal not between 2500 and 4000;

select ename,job,sal from employee where mgr is null;

select ename from employee where ename like '__A%';

select ename from employee where trim(ename) like '%T';

