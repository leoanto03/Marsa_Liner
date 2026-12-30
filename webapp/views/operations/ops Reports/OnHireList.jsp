<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<security:authorize access="hasRole('F0099_S')" var="isSearch" />
<security:authorize access="hasRole('F0099_A')" var="isAdd" />
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="hireList">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
         <table class="table table-striped b-t b-light table-hover dataTable no-footer">
          <thead class="dataTables-Main-Head">
           <tr>
            <!-- <th class="width_1" rowspan="2">
             <label class="i-checks m-b-none">
              <input type="checkbox" name="post[]">
              <i></i>
             </label>
            </th> -->
            <th class="sorting width_10"  st-sort="onHireId" rowspan="2">On Hire No</th>
            <th class="sorting width_5" st-sort="vesselName" rowspan="2">Vessel</th>
            <th class="sorting width_5" st-sort="voyageId" rowspan="2">Voyage</th>
            <th class="sorting width_15" st-sort="sectorName" rowspan="2">Service</th>
            <th class="sorting width_10" st-sort="onHireFrom" rowspan="2">OnHired On</th>
            <th class="width_10" colspan="2">OnHire ROB</th>
            <th class="width_10" colspan="2">OnHire Rate</th>
            <th class="sorting width_10" st-sort="onHireTo" rowspan="2">Redelivered On</th>
            <th  class="width_10" colspan="2">Redelivered ROB</th>
            <th class="width_15" colspan="2">Redelivered Rate</th>
           <th class="text-center  width_5"  rowspan="2">Action</th>
           </tr>
           <tr>
           <th class="sorting width_5"  st-sort="bunkerHireFromFo">FO</th>
            <th class="sorting width_5" st-sort="bunkerHireFromDo">DO</th>
            <th class="sorting width_5" st-sort="bunkerOnHireFromFo">FO</th>
            <th class="sorting width_5" st-sort="bunkerOnHireFromDo">DO</th>
            <th class="sorting width_5" st-sort="bunkerOnHireFromQty">FO</th>
            <th class="sorting width_5" st-sort="bunkerOnHireDoQty">DO</th>
            <th class="sorting width_5" st-sort="redeilveryFoQty">FO</th>
            <th class="sorting width_5" st-sort="redeilveryDoQty">DO</th>
           </tr>
          </thead>
          <tbody class="dataTables-Main-Body">
           <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objHireItem in displayedCollection" >
            <!-- <td class="width_1">
             <label class="i-checks m-b-none">
              <input type="checkbox" name="post[]">
              <i></i>
             </label>
            </td> -->
            <td class="sorting width_10">
            <a href="" ng-click="viewRow(objHireItem,$index)"><u>{{objHireItem.onHireId}}</u></a>
            </td>
            <td class="sorting width_5">{{objHireItem.vesselName}}</td>
             <td class="sorting width_5">{{objHireItem.voyageId}}</td>
            <td class="sorting width_5">{{objHireItem.sectorName}}</td>
            <td class="sorting width_10">{{objHireItem.onHireFrom}}</td>
            <td class="sorting width_5">{{objHireItem.bunkerHireFromFo}}</td>
            <td class="sorting width_5">{{objHireItem.bunkerHireFromDo}}</td>
            <td class="sorting width_5">{{objHireItem.bunkerOnHireFromFo}}</td>
            <td class="sorting width_5">{{objHireItem.bunkerOnHireFromDo}}</td>
            <td class="sorting width_10">{{objHireItem.onHireTo}}</td>
            <td class="sorting width_5">{{objHireItem.bunkerOnHireFromQty}}</td>
            <td class="sorting width_5">{{objHireItem.bunkerOnHireDoQty}}</td>
            <td class="sorting width_5">{{objHireItem.redeilveryFoQty}}</td>
            <td class="sorting width_5">{{objHireItem.redeilveryDoQty}}</td>
            <td class="td-actions text-center width_5" >
            <security:authorize access="hasRole('F0099_M')"> 
             <span>
              <i class="fa  fa-pencil text-success text" data-ng-click="editOnHire(objHireItem,$index)"></i>
             </span>
             </security:authorize>
             <security:authorize access="hasRole('F0099_D')">
             <span>
              <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteonHire(objHireItem.onHireId,$index)"></i>
             </span>
             </security:authorize>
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