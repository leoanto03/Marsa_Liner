<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<div class="app-footer wrapper-md b-t bg-light">
 <span class="pull-right">
  {{app.version}}
  <a href ui-scroll="app" class="m-l-sm text-muted">
   <i class="fa fa-long-arrow-up"></i>
  </a>
 </span>
 {{app.name}} &copy;  {{app.currentYear}}
<!--  <script type="text/JavaScript"> 
 var theDate=new Date() document.write(theDate.getFullYear()) </script>  -->
 <%-- <fmt:formatDate value="${date}" pattern="yyyy" />. --%>
<!--  {{app.currdate | date:'yyyy'}} --> 
</div>