 <div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <div class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
   <div class="col-sm-3 col-md-7 padding-right-0 padding-left-0 header-with-breadcrumb">
    <ol class="breadcrumb inline-block padding-left-0">
     <li><a>Master</a></li>
     <li><a x-ui-sref="app.master.scheduler.schedulertab">Scheduler Table</a></li>
    </ol>
   </div>
  <div class="col-sm-3 col-md-2 padding-right-0 padding-left-0">
 <div class="input-group">
  <span class="input-group-btn">
   <button class="glyphicon glyphicon-search btn btn-sm btn-default" type="button"></button>
  </span>
  <input type="text" st-search="" class="input-sm form-control table-search-filter" placeholder="Search">
 </div>
</div>
  </div>
   <div class="col-sm-6 col-xs-12 hidden-xs">
  <div class="panel-body no-padding">
   <div class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid ui-corner-all"
    st-table="displayedCollection" st-safe-src="rowCollection">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%"
     role="grid" aria-describedby="dt_basic_info" style="width: 100%;">
     <thead>
      <tr>
       <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th>
       <th class="sorting width_40" st-sort="scheInfo">Task Name</th>
       <th class="sorting width_40" st-sort="status">Status</th>
        <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody ng-repeat="objSchedulerItem in displayedCollection">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
       <td>{{objSchedulerItem.scheInfo}}</td>
       <td>{{objSchedulerItem.status}}</td>
       <td class=" td-actions text-center">
        <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objSchedulerItem,$index)"></i>
        </span>
        <span>
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objSchedulerItem.schedId,$index)"></i>
        </span>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
      <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  </div>


 <div class="col-xs-12 col-sm-6">
  <div class="panel-body no-padding">
   <div class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid ui-corner-all"
    st-table="displayedCollection1" st-safe-src="rowCollection1">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%"
     role="grid" aria-describedby="dt_basic_info" style="width: 100%;">
     <thead>
      <tr>
       <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th>
       <th class="sorting width_40" st-sort="scheInfo1">Task Name</th>
       <th class="sorting width_40" st-sort="status1">Status</th>
        <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody ng-repeat="objSchedulerItem in displayedCollection1">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
       <td>{{objSchedulerItem.scheInfo1}}</td>
       <td>{{objSchedulerItem.status1}}</td>
       <td class=" td-actions text-center">
        <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objSchedulerItem,$index)"></i>
        </span>
        <span>
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objSchedulerItem.schedId,$index)"></i>
        </span>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
      <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  </div>


   <div class="col-sm-6 col-xs-12 hidden-xs">
  <div class="panel-body no-padding">
   <div class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid ui-corner-all"
    st-table="displayedCollection2" st-safe-src="rowCollection2">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%"
     role="grid" aria-describedby="dt_basic_info" style="width: 100%;">
     <thead>
      <tr>
       <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th>
       <th class="sorting width_40" st-sort="scheInfo2">Task Name</th>
       <th class="sorting width_40" st-sort="status2">Status</th>
        <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody ng-repeat="objSchedulerItem in displayedCollection2">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
       <td>{{objSchedulerItem.scheInfo2}}</td>
       <td>{{objSchedulerItem.status2}}</td>
       <td class=" td-actions text-center">
        <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objSchedulerItem,$index)"></i>
        </span>
        <span>
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objSchedulerItem.schedId,$index)"></i>
        </span>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
      <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  </div>


 <div class="col-xs-12 col-sm-6">
  <div class="panel-body no-padding">
   <div class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid ui-corner-all"
    st-table="displayedCollection3" st-safe-src="rowCollection3">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%"
     role="grid" aria-describedby="dt_basic_info" style="width: 100%;">
     <thead>
      <tr>
       <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th>
       <th class="sorting width_40" st-sort="scheInfo3">Task Name</th>
       <th class="sorting width_40" st-sort="status3">Status</th>
        <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody ng-repeat="objSchedulerItem in displayedCollection3">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
       <td>{{objSchedulerItem.scheInfo3}}</td>
       <td>{{objSchedulerItem.status3}}</td>
       <td class=" td-actions text-center">
        <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objSchedulerItem,$index)"></i>
        </span>
        <span>
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objSchedulerItem.schedId,$index)"></i>
        </span>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
      <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  </div>

  <!-- end widget content -->
 </div>
</div>