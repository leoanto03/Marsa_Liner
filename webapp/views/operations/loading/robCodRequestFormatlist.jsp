<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<html>
<head>
   <style>
   table {border-collapse:collapse; table-layout:fixed;}
   table td {border:solid 1px #fab; width:100px; word-wrap:break-word;}
   </style>
</head>

<body>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
     <thead>
      <tr>
       <!-- <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></th> -->
       <th class="sorting width_10" st-sort="robCode">Rob Code</th> 
       <th class="sorting width_20" st-sort="customer">Customer</th> 
       <th class="sorting width_10" st-sort="vesselName">Vessel/Voyage</th>
       <th class="sorting width_10" st-sort="units">No Of units(20)</th>
       <th class="sorting width_10" st-sort="units">No Of units(40)</th>
       <th class="sorting width_30" st-sort="container">Container Number</th>
       <th class="sorting width_20" st-sort="robgiInvoiceNo">Invoice Number</th>
       <th class="sorting width_20" st-sort="trade"> Trade / Operation </th>
       <th class="sorting width_10 text-center">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objDistanceItem in displayedCollection">
    <!--  <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"> <i></i>
       </label></td> -->
       <td>{{objDistanceItem.robCode}}</td>
        <td>{{objDistanceItem.customer}}</td>
       <td>{{objDistanceItem.vesselName}}</td>
       <td>{{objDistanceItem.unit20}}</td>
       <td>{{objDistanceItem.unit40}}</td>
       <td>{{objDistanceItem.container}}</td> 
       <td>{{objDistanceItem.robgiInvoiceNo}}</td> 
       <td>{{objDistanceItem.trade}}</td> 
       <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span ng-if="objDistanceItem.trade != 'Approve' && objDistanceItem.trade == 'Reject' || objDistanceItem.trade =='Pending'" >
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objDistanceItem.robNo,$index)" ></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objDistanceItem.robNo,$index)"></i>
         </span>
        </security:authorize>
        <span>
          <i class="fa fa-eye" data-ng-click="view(objDistanceItem.robNo,$index)"></i>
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
  <!-- end widget content -->
 </div>
</div>

</body>
</html>