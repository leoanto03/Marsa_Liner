<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
   <div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th rowspan=2 class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </th>
       <th class="sorting width_20" st-sort="charterTermsVoyage">Voyage</th>
       <th class="sorting width_10" st-sort="port">Port</th>
       <th class="sorting width_20" st-sort="slotName">Slot</th>
       <th class="sorting width_15" st-sort="teus">Tues Utilized(%)</th>
       <th class="sorting width_15" st-sort="weight">Weight Utilized(%)</th>
       <th class="text-center">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="lVesselAllocationBean in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none" ng-if="displayedCollection[$index].charterTermsVoyage != displayedCollection[$index-1].charterTermsVoyage">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
       <td>
        <span class="tool-tip-span" ng-if="displayedCollection[$index].charterTermsVoyage != displayedCollection[$index-1].charterTermsVoyage">{{lVesselAllocationBean.charterTermsVoyage}}</span>
       </td>
       <td>{{lVesselAllocationBean.port}}</td>
       <td>{{lVesselAllocationBean.slotName}}</td>
       <td>{{lVesselAllocationBean.teus}}</td>
       <td>{{lVesselAllocationBean.weight}}</td>
       <!-- <td class=" td-actions text-center">
        <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editRow(lVesselAllocationBean.charterTermsVoyage,$index)"
          ng-if="displayedCollection[$index].charterTermsVoyage!=displayedCollection[$index-1].charterTermsVoyage"></i>
        </span>
        <span>
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(lVesselAllocationBean.charterTermsVoyage,$index)"
          ng-if="displayedCollection[$index].charterTermsVoyage!=displayedCollection[$index-1].charterTermsVoyage"></i>
        </span>
       </td> -->
       <td class="width_05 td-actions text-center">
			  <security:authorize access="hasRole('${form_code}_${modify}')">
				<span>
					<i class="fa  fa-pencil text-success text" data-ng-click="editRow(lVesselAllocationBean.charterTermsVoyage,$index)"
          				ng-if="displayedCollection[$index].charterTermsVoyage!=displayedCollection[$index-1].charterTermsVoyage"></i>
				</span>
			</security:authorize>
			 <security:authorize access="hasRole('${form_code}_${delete}')">
				<span>
					<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(lVesselAllocationBean.charterTermsVoyage,$index)"
          				ng-if="displayedCollection[$index].charterTermsVoyage!=displayedCollection[$index-1].charterTermsVoyage"></i>
				</span>
			</security:authorize>
		</td>
      </tr>
    </table>
   </div>
   <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
 </div>
</div>