<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.tempColor>th {
	padding: 0px 14px 0px 14px !important;
	font-size: 12px !important;
	background: #42a5f5 !important;
	vertical-align: bottom !important;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default" st-table="displayCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
    <div class="panel panel-default">
    	<div class="form-body form-horizontal">
			<div class="row m-t-sm">				
				<div class="col-sm-12 col-md-12 col-lg-9 ">
					<button class="btn btn-primary pull-right" type="button"
						data-ng-click="viewBunkerConfirmList();" style="margin-left: 70px;">
						Confirm List
					</button>
				 &nbsp;&nbsp;&nbsp;
					<button class="btn btn-primary pull-right" type="button"
						data-ng-click="viewAllConfirmList();">
						All Quote List
					</button>
				</div>
			</div>
		</div>
    
	  <div class="panel-body float-center padding-0">  	
	   <div class="table-responsive ">
	    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
	     <thead class="dataTables-Main-Head">
	      <tr>
	       <th class=""></th>
	       <th colspan=3 class="sorting" st-sort="bunkerRequestNo">Bunker Request No</th>
	       <th colspan=3 class="sorting" st-sort="miscellaneous">Vessel</th>
	       <th colspan=5 class="sorting" st-sort="portName">Port of Supply</th>
	       <th colspan=5 class="sorting" st-sort="fuelQty">Quantity</th>
	      </tr>
	     </thead>
	     <tbody data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayCollection">
	      <tr>
	       <td class="width_1 text-left">
	        <label class="i-checks m-b-none">
	         <input type="checkbox" name="selectedTypes[]" ng-checked="selection.indexOf(objItem.quotationId) > -1" value="{{objItem.quotationId}}"
	          ng-click="toggleSelection(objItem.quotationId)" class="bulk-delete">
	         <i></i>
	        </label>
	       </td> 
	       <td colspan=3 class="width_1 text-left">
	       		<span style="font-weight: bold;">{{objItem.bunkerRequestNo}}
	       		<i data-ng-if="objItem.subList.length > 0" data-ng-class="!objItem.isSubListStatus ? 'glyphicon glyphicon-plus' : 'glyphicon glyphicon-minus' " data-ng-click="loadSubList(objItem.rowNo)" style="color:red;"></i>
	       		</span>
	       </td>
	        <td colspan=3 class="width_1 text-left"  data-ng-bind="objItem.vesselName" style="font-weight: bold;"></td>
	        <td colspan=5 class="width_2 text-left"  data-ng-bind="objItem.portName" style="font-weight: bold;"></td>
	        <td colspan=5 class="width_2 text-left"  data-ng-bind="objItem.fuelQty" style="font-weight: bold;"></td>
	      </tr>
	      	<tr class="tempColor"
												data-ng-if="objItem.subList.length > 0 && objItem.isSubListStatus">
												<th class="width_1 text-center" style="background: rgba(255, 255, 225, .15) !important;"></th>
												<th class="width_1 text-center" style="background: rgba(255, 255, 225, .15) !important;"></th>
												<th class="width_1 text-center">S.No</th>
												<th class="width_8 text-center">Quotation No</th>
												<th class="width_15 text-center">Supplier Name</th>
												<th class="width_10 text-center">Quotation Date</th>
												<th class="width_1 text-center">HFO</th>
												<th class="width_1 text-center">VLSFO</th>
												<th class="width_1 text-center">ULSFO</th>
												<th class="width_1 text-center">MGO</th>
												<th class="width_1 text-center">LSMGO</th>
												<th class="width_2 text-center">Barging Fees</th>
												<th class="width_2 text-center">Miscellaneous</th>
												<th class="width_5 text-center">Total Bunker Amount</th>
												<th class="width_7 text-center">Status</th>
												<th class="width_7 text-center">Action</th>
												<th class="width_1 text-center" style="background: rgba(255, 255, 225, .15) !important;"></th>
												<th class="width_1 text-center" style="background: rgba(255, 255, 225, .15) !important;"></th>
											</tr>
											<tr data-ng-repeat="(trIndex, objSub) in objItem.subList"
												data-ng-if="objItem.subList.length > 0 && objItem.isSubListStatus">
												<td class="width_1 text-center" style="background: rgba(255, 255, 225, .15) !important;"></td>
												<td class="width_1 text-center" style="background: rgba(255, 255, 225, .15) !important;"></td>
												<td class="width_1 text-center">{{trIndex+1}}</td>
												<td class="width_8 text-center"><a ng-click="view(objSub.quotationId)">{{objSub.quotationId}} 
			         </a>
	       </td>
	        <td class="width_15 text-center" data-ng-bind="objSub.supplierName"></td>
	        <td class="width_10 text-center" data-ng-bind="objSub.qdate"></td>
	        <td class="width_1 text-center"><span data-ng-if="objSub.fueloil === null">0</span><span data-ng-if="objSub.fueloil !== null">{{objSub.fueloil |  number:2}}</span></td>
	        <td class="width_1 text-center"><span data-ng-if="objSub.fuelOilLs === null">0</span><span data-ng-if="objSub.fuelOilLs !== null">{{objSub.fuelOilLs |  number:2}}</span></td>
	        <td class="width_1 text-center"><span data-ng-if="objSub.fuelOilUls === null">0</span><span data-ng-if="objSub.fuelOilUls !== null">{{objSub.fuelOilUls |  number:2}}</span></td>
	        <td class="width_1 text-center"><span data-ng-if="objSub.gasoil === null">0</span><span data-ng-if="objSub.gasoil !== null">{{objSub.gasoil |  number:2 }}</span></td>
	        <td class="width_1 text-center"><span data-ng-if="objSub.lsMgo === null">0</span><span data-ng-if="objSub.lsMgo !== null">{{objSub.lsMgo |  number:2 }}</span></td>
	        <td class="width_2 text-center"><span data-ng-if="objSub.totalbarging === null">0</span><span data-ng-if="objSub.totalbarging !== null">{{objSub.totalbarging |  number:2 }}</span></td>
	        <td class="width_2 text-center"><span data-ng-if="objSub.miscellaneous === null">0</span><span data-ng-if="objSub.miscellaneous !== null">{{objSub.miscellaneous |  number:2 }}</span></td>
	        <td class="width_5 text-center"><span data-ng-if="objSub.totalbunkeramount === null">0</span><span data-ng-if="objSub.totalbunkeramount !== null">{{objSub.totalbunkeramount |  number:2 }}</span></td>
	        <td class="width_8 text-center"><span data-ng-if="objSub.confirmApproveStatus === 'Approved'"> {{objSub.confirmApproveStatus}}</span><span data-ng-if="objSub.confirmApproveStatus !== 'Approved'">{{objSub.approveStatus}}</span></td>
	        <td class="td-actions text-center width_5">
				<security:authorize access="hasRole('${form_code}_${modify}')"> 
		        <span class="edit-button  padding-right-5" data-ng-click="edit(objSub)" data-tooltip="Edit Row">
		         <i class="fa  fa-pencil text-success text"></i>
		        </span></security:authorize>
		        
		        <security:authorize access="hasRole('${form_code}_${approve}')">
	         	<span class="edit-button  padding-right-5"  data-ng-if="objSub.approveStatus === 'Not Approved' " 
	         	data-ng-click="addDraftDetaills(objSub)" >
		         <i class="fa  fa-check-circle text-dark text"></i>
		        </span>
		        <span class="edit-button  padding-right-5"  data-ng-if="objSub.approveStatus == 'Draft Approved' && objSub.confirmApproveStatus !== 'Approved'" 
	         	data-ng-click="approve(objSub)" >
		         <i class="fa fa-check-square-o  text"></i>
		        </span>
		        
	         	<!-- <button class="btn btn-success" ng-click="approve(objItem)">Approve</button> -->
	         	</security:authorize>
	         	
		         <security:authorize access="hasRole('${form_code}_${delete}')">
		        <span class="delete-button"  data-ng-if="objSub.approveStatus ==='Not Approved' || (objSub.approveStatus == 'Draft Approved' && objSub.confirmApproveStatus !== 'Approved')" 
		       		 data-ng-click="deleteRow(objSub,$index)" tooltip="Delete Row">
		         <i class="fa fa-trash-o text-danger-dker text"></i>
		        </span></security:authorize>
	      	</td>
												<td class="width_1 text-center" style="background: rgba(255, 255, 225, .15) !important;"></td>
												<td class="width_1 text-center" style="background: rgba(255, 255, 225, .15) !important;"></td>
											</tr>
	      <tr x-ng-show="showEmptyLabel">
	       <td colspan="9">No Records Found</td>
	      </tr>
	      </tbody>
	      </table>
	   <footer class="panel-footer">
	    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
	   </footer>
	   </div>
	  </div> <!-- /panel-body -->
	</div> <!-- /panel, panel-default -->
 </div>
</div>
