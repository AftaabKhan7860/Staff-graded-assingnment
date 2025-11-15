<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<html>
<head>
    <title>Update Student</title>
    <style>
        /* (You can copy the same CSS styles from create-student.jsp) */
        body { font-family: Arial, sans-serif; margin: 20px; }
        .form-container { width: 500px; padding: 20px; border: 1px solid #ccc; border-radius: 5px; }
        .form-row { margin-bottom: 15px; }
        .form-row label { display: block; margin-bottom: 5px; }
        .form-row input, .form-row select { width: 100%; padding: 8px; box-sizing: border-box; }
        .btn { padding: 10px 15px; background-color: #4CAF50; color: white; border: none; border-radius: 4px; cursor: pointer; }
    </style>
</head>
<body>
    <h1>Update Student Details</h1>
    
    <div class="form-container">
        <form:form action="/students/update/${student.id}" modelAttribute="student" method="post">
            
            <div class="form-row">
                <label>First Name:</label>
                <form:input path="firstName" />
            </div>
            <div class="form-row">
                <label>Last Name:</label>
                <form:input path="lastName" />
            </div>
            <div class="form-row">
                <label>Email:</label>
                <form:input path="email" />
            </div>
            <div class="form-row">
                <label>Course:</label>
                <form:select path="course.id">
                    <c:forEach items="${allCourses}" var="course">
                        <form:option value="${course.id}" label="${course.name}" 
                                     selected="${student.course.id == course.id ? 'true' : 'false'}" />
                    </c:forEach>
                </form:select>
            </div>
            
            <button type="submit" class="btn">Update Student</button>
        </form:form>
    </div>
</body>
</html>