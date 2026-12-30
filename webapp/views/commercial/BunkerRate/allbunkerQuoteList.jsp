<script src="https://ajax.googleapis.com/ajax/libs/angularjs/1.7.9/angular-animate.min.js"></script>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.dataTables-Main-Head th {
  height: 42px;
  line-height: 42px;
  white-space: nowrap;
}
table {
  table-layout: fixed;
}
.slide-toggle {
  transition: all 0.35s ease-in-out;
  overflow: hidden;
}

.slide-toggle.ng-hide {
  opacity: 0;
  transform: translateY(-10px);
}

.slide-toggle.ng-hide-remove,
.slide-toggle.ng-hide-add {
  display: table-row !important;
}

/* smoother animation */
.slide-toggle.ng-hide-add {
  animation: slideUp 0.35s ease-in-out forwards;
}

.slide-toggle.ng-hide-remove {
  animation: slideDown 0.35s ease-in-out forwards;
}

@keyframes slideDown {
  from {
    opacity: 0;
    transform: translateY(-15px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

@keyframes slideUp {
  from {
    opacity: 1;
    transform: translateY(0);
  }
  to {
    opacity: 0;
    transform: translateY(-15px);
  }
}

.rotate-icon {
  transition: transform 0.35s ease;
}

.rotate {
  transform: rotate(180deg);
}

.tempColor th {
  white-space: normal !important;
  word-break: break-word;
  height: auto !important;
  line-height: 1.4 !important;
  padding: 6px 4px !important;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default" st-table="displayCollection" st-safe-src="rowCollection">
  <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
	 <div class="row  m-n">
	  <div class="col-md-6 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
	   <state-breadcrumbs ng-hide="hideBreadcrumb"></state-breadcrumbs>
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
	     </div>
	    <div class="col-md-6  p-l-0">
	       <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
	    </div>
	   </div>
	  </div>
	 </div>
	</div>
    <div class="panel panel-default">    
	  <div class="panel-body float-center padding-0">  	
	   <div class="table-responsive ">
	    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
	 <colgroup>
  <col style="width:3%">
  <col style="width:4%">
  <col style="width:7%">
  <col style="width:15%"> 
  <col style="width:8%">
  <col style="width:4%">
  <col style="width:4%">
  <col style="width:4%">
  <col style="width:4%">
  <col style="width:4%">
  <col style="width:6%">  
  <col style="width:7%">  
  <col style="width:7%">  
  <col style="width:7%">  
  <col style="width:8%">  
  <col style="width:5%">
</colgroup>
	     <thead class="dataTables-Main-Head">
	      <tr>
	       <th colspan=3 class="sorting" st-sort="bunkerRequestNo">Bunker Request No</th>
	       <th colspan=4 class="sorting" st-sort="miscellaneous">Vessel</th>
	       <th colspan=4 class="sorting" st-sort="portName">Port of Supply</th>
	       <th colspan=4 class="sorting" st-sort="fuelQty">Quantity</th>
	      </tr>
	     </thead>
	     <tbody data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayCollection">
	      <tr>
	       <td colspan=3 class="width_2 text-left">
	       		<span style="font-weight: bold;">{{objItem.bunkerRequestNo}}
	       		<i data-ng-if="objItem.subList.length > 0"
										ng-class="{
     'glyphicon glyphicon-plus rotate-icon': !objItem.isSubListStatus,
     'glyphicon glyphicon-minus rotate-icon rotate': objItem.isSubListStatus
   }"
										ng-click="loadSubList(objItem.rowNo)"
										style="color: red; cursor: pointer;"> </i>
								</span>
	       </td>
	        <td colspan=4 class="width_1 text-left"  data-ng-bind="objItem.vesselName" style="font-weight: bold;"></td>
	        <td colspan=4 class="width_2 text-left"  data-ng-bind="objItem.portName" style="font-weight: bold;"></td>
	        <td colspan=4 class="width_2 text-left"  data-ng-bind="objItem.fuelQty" style="font-weight: bold;"></td>
	      </tr>
							<tr class="tempColor slide-toggle"
								ng-show="objItem.subList.length > 0 && objItem.isSubListStatus">
								<th class="width_2 text-center"
									style="background: rgba(255, 255, 225, .15) !important;"></th>
								<th class="width_2 text-center">S.No</th>
								<th class="width_8 text-center">Quotation No</th>
								<th class="width_15 text-center">Supplier Name</th>
								<th class="width_10 text-center">Quotation Date</th>
								<th class="width_1 text-center">HFO</th>
								<th class="width_1 text-center">VLSFO</th>
								<th class="width_1 text-center">ULSFO</th>
								<th class="width_1 text-center">MGO</th>
								<th class="width_1 text-center">LSMGO</th>
								<th class="width_2 text-center"
									style="white-space: normal; word-break: break-word;">Barging<br />Fees
								</th>
								<th class="width_2 text-center"
									style="white-space: normal; word-break: break-word;">Miscellaneous</th>
								<th class="width_5 text-center"
									style="white-space: normal; word-break: break-word;">Total
									Bunker<br />Amount
								</th>
								<th class="width_7 text-center">Status</th>
								<th class="width_7 text-center">Files</th>
								<th class="width_1 text-center"
									style="background: rgba(255, 255, 225, .15) !important;"></th>
							</tr>
							<tr class="slide-toggle" ng-repeat="(trIndex, objSub) in objItem.subList"
												ng-show="objItem.subList.length > 0 && objItem.isSubListStatus">
												<td class="width_1 text-center" style="background: rgba(255, 255, 225, .15) !important;"></td>
												<td class="width_1 text-center">{{trIndex+1}}</td>
												<td class="width_8 text-center">
													<a ng-click="view1(objSub.quotationId)">
													<span tooltip="{{objSub.quotationId}}" class="tool-tip-span font-blue">{{objSub.quotationId}}</span>
		         									</a>
		         								</td> 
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
								<td class="width_7 text-center"><span
									ng-if="objSub.files && objSub.files.length > 0"> <span
										ng-repeat="f in objSub.files"
										style="display: block; margin: 2px 0;"> 
											<a ng-if="!f.downloading"
											ng-click="downloadFile(f.filepath, f.filename, f)"
											title="{{f.filename}}"
											style="cursor: pointer; font-size: 11px; color: #337ab7; display: block; max-width: 90px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; text-decoration: underline;">
												{{f.filename}} </a> <span
											ng-if="f.downloading"
											style="font-size: 11px; color: #337ab7;"> <i
												class="fa fa-spinner fa-spin"></i> Loading...
										</span>

									</span>
								</span> <span ng-if="!objSub.files || objSub.files.length === 0"
									style="color: #bbb;">&#8212;</span></td>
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
	   <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-danger" ng-click="cancelConfirm()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
	  </div> <!-- /panel-body -->
	</div> <!-- /panel, panel-default -->
 </div>
</div>