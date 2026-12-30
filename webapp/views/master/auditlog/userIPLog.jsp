<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
<%--  <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%> --%>
  <div class="panel-body">
   <form name="userIpLogForm" method="post" class="form-horizontal" >
    <div class="row pl2pc pr10pc">
     <div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label">From Date</label>
       <div class="col-md-7">
        <ng-bs3-datepicker data-ng-model="userIPLog.dateFrom" />
       </div>
      </div> 
     </div>
     <div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label">To Date</label>
       <div class="col-md-7">
        <ng-bs3-datepicker data-ng-model="userIPLog.dateTo" />
       </div>
      </div>
     </div>
     <div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label">Employee</label>
       <div class="col-md-7">
        <selectivity list="employeeList" property="userIPLog.employeeId" id="employeeId" data-ng-model="userIPLog.employeeId" name="employeeId" form-name="userIPLogForm"
         friendly-name="employeeId"> </selectivity>
       </div>
      </div>
     </div>
     <div class="col-md-3">
      <div class="form-group">
       <label class="col-md-5 control-label">Action</label>
       <div class="col-md-7">
        <selectivity list="actionList" property="userIPLog.actionType"  data-ng-model="userIPLog.actionType" form-name="userIPLogLogForm"
         friendly-name="Table Name"> </selectivity>
       </div>
      </div>
     </div>
    </div>
    <!-- /row -->
    <div class="form-actions text-center">
     <div class="row ">
      <div class="col-md-offset-5 col-md-2">
       <button class="btn btn-success" type="button" ng-click="getUserIPLogList()">
        <i class="fa fa-search"></i>
        Search
       </button>
      </div>
     </div>
    </div>
   </form>
   </div>
   </div>
   <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
	  <div class="panel-heading panel-heading-list  font-bold">
  
   <%@include file="/views/layout/panel-header.jsp"%>
  </div>
<div class="panel-body float-left padding-0" style="width: 100%">
  <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border: 0px solid Red">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="sorting width_20" st-sort="employeeId">Employee</th>
       <th class="sorting width_20" st-sort="createdOn">IP</th>
       <th class="sorting width_20" st-sort="createdOn">Date Time</th>
       <th class="sorting width_20" st-sort="action">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="userIPLogItem in displayedCollection">
       <td>{{userIPLogItem.employeeId}} </td>
       <td>{{userIPLogItem.ipAddres}}</td>
       <td>{{userIPLogItem.logdate}}</td>
       <td>{{userIPLogItem.actionType}}</td>
      </tr>
     </tbody>
    </table>
    <footer class="panel-footer">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
    </footer>
  </div>
  <!-- /panel-body -->
  <!-- wrapper-md -->
 </div>
 <!-- Panel Body close -->
</div>
</div>

