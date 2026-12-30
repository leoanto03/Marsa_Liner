<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid" aria-describedby="dt_basic_info"
     style="width: 100%;">
     <thead>
      <tr>
       <th class="width_1"></th>
       <th class="sorting width_20" st-sort="serviceCode">Service Code</th>
       <th class="sorting width_20" st-sort="vesselCode">Vessel Code</th>
       <th class="sorting width_20" st-sort="vaoCode">VAO</th>
       <th class="sorting width_20" st-sort="capacity">Capacity @ 14 MT</th>
       <th class="sorting width_30" st-sort="tonnage">Tonnage</th>
       <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="lServiceallocationBean in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none" ng-if="displayedCollection[$index].serviceCode != displayedCollection[$index-1].serviceCode">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
       <td>
        <span class="tool-tip-span" ng-if="displayedCollection[$index].serviceCode != displayedCollection[$index-1].serviceCode">{{lServiceallocationBean.serviceCode}}</span>
       </td>
       <td>{{lServiceallocationBean.vesselCode}}</td>
       <td>{{lServiceallocationBean.vaoCode}}</td>
       <td>{{lServiceallocationBean.capacity}}</td>
       <td>{{lServiceallocationBean.tonnage}}</td>
       <td class=" td-actions text-center">
       <security:authorize access="hasRole('${form_code}_${modify}')">
        <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editRow(lServiceallocationBean.serviceCode,$index)"
          ng-if="displayedCollection[$index].serviceCode!=displayedCollection[$index-1].serviceCode"></i>
        </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
        <span>
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(lServiceallocationBean.allocId,$index)"
          ng-if="displayedCollection[$index].serviceCode!=displayedCollection[$index-1].serviceCode"></i>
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