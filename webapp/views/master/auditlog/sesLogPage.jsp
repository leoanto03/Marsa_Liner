<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form name="sesLogForm" method="post" class="form-horizontal" novalidate>
    <div class="row pl2pc pr10pc">
     <div class="col-md-4">
      <div class="form-group">
       <label class="col-md-5 control-label">Date</label>
       <div class="col-md-7">
        <ng-bs3-datepicker data-ng-model="sesLog.createdOn" />
       </div>
      </div>
     </div>
     <div class="col-md-4">
      <div class="form-group">
       <label class="col-md-5 control-label">Employee</label>
       <div class="col-md-7">
        <selectivity list="employeeList" property="sesLog.employeeId" id="employeeId" ng-model="sesLog.employeeId" name="employeeId" form-name="userLogForm"
         friendly-name="employeeId"> </selectivity>
       </div>
      </div>
     </div>
     <div class="col-md-4">
      <div class="form-group">
       <div class="col-md-offset-6 col-md-3 col-md-6">
        <button class="btn btn-success" type="button" ng-click="getSesLogList()">
         <i class="fa fa-search"></i>
         Search
        </button>
       </div>
      </div>
     </div>
    </div>
    <!-- /row -->
   </form>
   <div class="table-responsive " style="border: 0px solid red" st-table="displayedCollection" st-safe-src="rowCollection">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" role="grid" aria-describedby="dt_basic_info">
     <thead class="dataTables-Main-Head">
      <tr>
       <!--  <th class="width_1"></th> -->
       <th class="sorting width_10" st-sort="employeeId">Employee</th>
       <th class="sorting width_10" st-sort="action">Action</th>
       <th class="sorting width_10" st-sort="fieldName">Ip Address</th>
       <th class="sorting width_10" st-sort="createdOn">Date Time</th>
      </tr>
     </thead>
     <tbody>
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="sesLogCollections in displayedCollection">
       <td>{{sesLogCollections.employeeId}} - {{sesLogCollections.employeeName}}</td>
       <td>{{sesLogCollections.action}}</td>
       <td>{{sesLogCollections.ipAddress}}</td>
       <td>{{sesLogCollections.createdOn}}</td>
      </tr>
     </tbody>
    </table>
    <footer class="panel-footer">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
    </footer>
   </div>
  </div>
 </div>
</div>