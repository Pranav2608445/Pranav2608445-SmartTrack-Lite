<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html><head><title>Student Dashboard | SmartTrack Lite</title><link rel="stylesheet" href="<c:url value='/css/style.css'/>"></head>
<body>
<nav><b>SmartTrack Lite</b><div class="nav-links"><a class="active" href="<c:url value='/student/dashboard'/>">Dashboard</a><a href="<c:url value='/jobs'/>">Find Jobs</a><a href="<c:url value='/logout'/>">Logout</a></div></nav>
<main>
  <section class="welcome"><div><p class="eyebrow">STUDENT PORTAL</p><h1>Welcome back, <c:out value="${sessionScope.user.name}"/>!</h1><p>Explore opportunities and keep track of your placement applications in one place.</p></div><a class="button-link" href="<c:url value='/jobs'/>">Explore jobs</a></section>
  <c:if test="${not empty error}"><p class="alert error"><c:out value="${error}"/></p></c:if>
  <div class="section-heading"><div><h2>My applications</h2><p>Track the progress of jobs you have applied for.</p></div><span class="count-pill"><c:out value="${applications.size()}"/> applications</span></div>
  <c:choose><c:when test="${empty applications}">
    <section class="empty-state"><div class="empty-icon">⌕</div><h3>You haven't applied to any jobs yet</h3><p>Browse the available opportunities and apply for a role that matches your interests.</p><a class="button-link" href="<c:url value='/jobs'/>">Browse available jobs</a></section>
  </c:when><c:otherwise>
    <div class="table-wrap"><table><tr><th>Company</th><th>Position</th><th>Applied on</th><th>Application status</th></tr>
    <c:forEach items="${applications}" var="a"><tr><td><strong><c:out value="${a.companyName}"/></strong></td><td><c:out value="${a.jobTitle}"/></td><td><c:out value="${a.applicationDate}"/></td><td><span class="status"><c:out value="${a.status}"/></span></td></tr></c:forEach></table></div>
  </c:otherwise></c:choose>
</main></body></html>