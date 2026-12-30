<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
   <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </th>
       <th class="sorting" st-sort="vesselCode">Vessel Code</th>
       <th class="sorting" st-sort="vesselName">Vessel Name</th>
       <th class="sorting" st-sort="isFlag">Type Of Operation</th>
       <th class="sorting" st-sort="owner">Owner</th>
       <th class="sorting" st-sort="imoNumber">IMO Number</th>
       <th class="sorting" st-sort="status">Status</th>
       <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objVesselMasterItem in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
       <!--        <td class="">{{objVesselMasterItem.vesselCode}}</td> -->
       <td>
        <a ng-click="view(objVesselMasterItem.vesselCode,objVesselMasterItem.vesAppId)">
         <span tooltip="{{objVesselMasterItem.vesselCode}}" class="tool-tip-span font-blue">{{objVesselMasterItem.vesselCode}}</span>
        </a>
       </td>
       <td class="sorting ">{{objVesselMasterItem.vesselName}}</td>
        <td class="sorting ">{{objVesselMasterItem.isFlag}}</td>
       <td class="sorting ">{{objVesselMasterItem.owner}}</td>
       <td class="sorting ">{{objVesselMasterItem.imoNumber}}</td>
        <td class="sorting ">{{objVesselMasterItem.status}} </td>
       <td class=" td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objVesselMasterItem.vesselCode,objVesselMasterItem.vesAppId,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objVesselMasterItem.vesselCode,objVesselMasterItem.vesAppId,$index)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${loc_flag}')"> 
									<span> <i class="fa fa-refresh text-success"
										style="color: blue;" title="SyncVessel" aria-hidden="true"
										data-ng-click="syncVessel(objVesselMasterItem.vesselCode,$index)"></i>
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