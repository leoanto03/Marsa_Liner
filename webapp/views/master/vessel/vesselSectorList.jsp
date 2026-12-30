<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="row">
  <div class="col-sm-12 col-md-12 col-lg-12">
   <span class ="padding-left-10">
     <a class="btn btn-success btn-sm" data-ng-click="helpVideo('Vessel_Allocation','Vessel Allocation Help')"> Help video </a>           
      </span>
     
     </div>
 </div> 
  <div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1"></th>
       <!-- <th class="sorting " st-sort="serviceId">Service Id</th> -->
       <th class="sorting " st-sort="sector">Service</th>
       <th class="sorting " st-sort="vesselName">Vessel</th>
       <th class="sorting " st-sort="totalCapacity">Capacity</th>
       <th class="">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objVesselSectorItem in displayedCollection">
      <td class="">
        <label class="i-checks m-b-none" ng-if="displayedCollection[$index].serviceId != displayedCollection[$index-1].serviceId">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
 		<!-- <td>
        <span class="tool-tip-span" ng-if="displayedCollection[$index].serviceId!= displayedCollection[$index-1].serviceId">{{objVesselSectorItem.serviceId}}</span>
       </td> -->
       <td>{{objVesselSectorItem.sector}}</td>
       <td>{{objVesselSectorItem.vesselName}}</td>
       <td>{{objVesselSectorItem.totalCapacity}}</td>
       <td class="td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
        <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editedRow(objVesselSectorItem.serviceId,$index)"  ng-if="displayedCollection[$index].serviceId!=displayedCollection[$index-1].serviceId"></i>
        </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
        <span>
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objVesselSectorItem.serviceId,$index)" ng-if="displayedCollection[$index].serviceId!=displayedCollection[$index-1].serviceId"></i>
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
 </div>
</div>