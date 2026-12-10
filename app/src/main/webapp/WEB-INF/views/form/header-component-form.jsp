<%@ page trimDirectiveWhitespaces="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<link rel="stylesheet" type="text/css" href="<c:url value='/css/banner-component-form.css' />" />

<div class="component-form-card">
    <form:form action="${pageContext.request.contextPath}/save_component" modelAttribute="componentForm" method="post">
        <form:hidden path="id" value='${componentForm.id }'/>
        <form:hidden path="template" value='${componentForm.template }' />
        <form:hidden path="entityType" value='${componentForm.entityType }' />

        <div class="component-form-grid">
            <div class="component-form-group">
                <label for="imageUrl" class="component-form-label">Logo Url</label>
                <form:input path="imageUrl" id="imageUrl" cssClass="component-form-control" placeholder="https://res.cloudinary.com/..." />
                <form:errors path="imageUrl" cssClass="component-form-error" />
            </div>

            <div class="component-form-group">
                <label for="tagLine" class="component-form-label">Banner text</label>
                <form:input path="tagLine" id="tagLine" cssClass="component-form-control" placeholder="Enter tagline" />
                <form:errors path="tagLine" cssClass="component-form-error" />
            </div>

            <div class="component-form-group">
                <label for="navbarUid" class="component-form-label">Navbar uid</label>
                <form:input path="navbarUid" id="navbarUid" cssClass="component-form-control" placeholder="Navbar uid" />
                <form:errors path="navbarUid" cssClass="component-form-error" />
            </div>
            
            <div class="component-form-group">
                <label for="navbarColor" class="component-form-label">Navbar color</label>
                <form:input path="navbarColor" id="navbarColor" cssClass="component-form-control" placeholder="#Hex color" />
                <form:errors path="navbarColor" cssClass="component-form-error" />
            </div>
            
            <div class="component-form-group">
                <label for="font" class="component-form-label">Navbar font</label>
                <form:input path="font" id="font" cssClass="component-form-control" placeholder="Navbar font" />
                <form:errors path="font" cssClass="component-form-error" />
            </div>
            
            <div class="component-form-group">
                <label for="fontSize" class="component-form-label">Navbar font size</label>
                <form:input path="fontSize" id="fontSize" cssClass="component-form-control" placeholder="Navbar font size" />
                <form:errors path="fontSize" cssClass="component-form-error" />
            </div>
            
            <div class="component-form-group">
                <label for="fontColor" class="component-form-label">Navbar font color</label>
                <form:input path="fontColor" id="fontColor" cssClass="component-form-control" placeholder="Navbar font color" />
                <form:errors path="fontColor" cssClass="component-form-error" />
            </div>

            <!-- Approval Status -->
            <div class="component-form-group">
                <label for="approvalStatus" class="component-form-label">Approval Status</label>
                <form:select path="approvalStatus" id="approvalStatus" cssClass="component-form-control">
                    <c:forEach var="status" items="${approvalStatuses}">
                        <form:option value="${status}" label="${status}" />
                    </c:forEach>
                </form:select>
                <form:errors path="approvalStatus" cssClass="component-form-error" />
            </div>
        </div>

        <!-- Action Buttons -->
        <div class="component-form-actions">
            <button type="submit" class="btn-save-component">Save Component</button>
        </div>
    </form:form>
</div>
