<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">

 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
 <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
 <div class="row  m-n">
  <div class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
   <state-breadcrumbs></state-breadcrumbs>
  </div>
  <div class="col-md-6 text-right padding-right-0">
   <div class="row">
    <div class="col-md-6 p-r-3">
     <div class="btn btn-sm btn-info">
      <span ng-click="changeFont(3)" class="inline-block padding-both-side-2">
       <i class="fa fa-font"></i>
      </span>
      <span ng-click="changeFont(1)" class="inline-block padding-both-side-2">
       <i class="fa fa-plus"></i>
      </span>
      <span ng-click="changeFont(2)" class="inline-block padding-both-side-2">
       <i class="fa fa-minus"></i>
      </span>
     </div>
      <button class="btn btn-sm btn-info" ng-click="refresh()">
      <i class="icon-refresh"></i>
     </button>
     <button class="btn btn-sm btn-danger" ng-click="deleteSelected()" ng-hide="hideEditIcon">
      <span class="fa fa-trash-o"></span>
     </button>
    </div>
    <div class="col-md-6  p-l-0 p-r-0">
     <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
    </div>
   </div>
  </div>
 </div>
</div>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%"
     role="grid" aria-describedby="dt_basic_info" style="width: 100%;">
     <thead>
      <tr>
       <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th>
       <!-- <th class="sorting width_20" st-sort="finyearId">Financial Year Id</th> -->
       <th class="sorting width_20" st-sort="finyearStart">Financial Year Start</th>
       <th class="sorting width_30" st-sort="finyearEnd">Financial Year End</th>
       <th class="sorting width_30" st-sort="finyearShortId">Financial Short Id</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objFinyearItem in displayedCollection">
       <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td>
       <!-- <td>{{objFinyearItem.finyearId}}</td> -->
       <td>{{objFinyearItem.finyearStart}}</td>
       <td>{{objFinyearItem.finyearEnd}}</td>
       <td>{{objFinyearItem.finyearShortId}}</td>
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
  <!-- end widget content -->
 </div>
</div>