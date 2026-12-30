 <style>
 .ngdialog-overlay{
 
 }
 .ngdialog{
    z-index: 1000;
 }
.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 30%;
    width: 85%; 
    position: absolute;
    top: 20%;
    left: 7%;
    margin: 0 auto;
}
</style>
<div class="wrapper-md">
	
<div class="panel-body float-left padding-0" >
	<form name="purchaseInvoiceDueDateForm" class="form-horizontal" novalidate>	
		<div class="row">
	  		<div class="col-sm-12">
				<div class="table-responsive clear">
						<table class="table table-striped b-t b-light">
							<thead>
								<tr>
									<th colspan=1 class="width_1"></th>
									
									<th colspan=1 class="width_40 text-center">Other Cost Type</th>
									<th colspan=1 class="width_28 text-center">Estimated Amount<span style="color: red;"></span></th>
									<th colspan=1 class="width_28 text-center">Corrected Estimated Amount<span style="color: red;"></span></th>
									<th colspan=1 class="width_28 text-center">Transaction No<span style="color: red;"></span></th>
									<th colspan=1 class="width_28 text-center">Remarks<span style="color: red;"></span></th>
										
								</tr>
							</thead>
							<tbody >
								<tr ng-repeat="(trIndex, row) in  disbursementAlloc.otherChargeList ">
									<td class="width_1"><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="row.select" ng-change="calculateEstPopupOther(disbursementAlloc.otherChargeList)"
											ng-disabled="row.status=='Approved'" ><i></i></label></td>
									<!--  <td class="width_2 text-center"><input type="text" class="b-none text-center" ng-model="row.slNo" /></td> -->
									<td class="width_30">
										<div class="row"> 
											<div class="col-xs-12">
											
											  <span tooltip="{{row.chargeType}}" class="tool-tip-span text-right" ng-bind="row.chargeType"></span>
												<!-- <input type="text" class="form-control input-sm"
													id="chargeType{{trIndex}}" ng-model="row.chargeType"
													name="chargeType{{trIndex}}"  
													friendly-name="{{ 'Row' + $index + '(chargeType)'}}" disabled="true" /> -->
											</div>
										</div>
									</td>						      	
									<td class="width_30">
										<div class="row">
											<div class="col-xs-12">
											
				            <span tooltip="{{row.bcAmount}}" class="tool-tip-span text-right" ng-bind="row.bcAmount | number:3"></span>
											
											<!-- 	<input type="text" class="form-control input-sm"
													id="bcAmount{{trIndex}}" ng-model="row.bcAmount"
													name="bcAmount{{trIndex}}" 
													friendly-name="{{ 'Row' + $index + '(bcAmount)'}}" disabled="true" /> -->
											</div>
										</div>
									</td>
									
									
										<td class="width_30">
										<div class="row">
											<div class="col-xs-12">
											
				            <span tooltip="{{row.tax}}" class="tool-tip-span text-right" ng-bind="row.bcAmountCorrected | number:3"></span>
											
											<!-- 	<input type="text" class="form-control input-sm"
													id="bcAmount{{trIndex}}" ng-model="row.bcAmount"
													name="bcAmount{{trIndex}}" 
													friendly-name="{{ 'Row' + $index + '(bcAmount)'}}" disabled="true" /> -->
											</div>
										</div>
									</td>
									
									<td class="width_30">
										<div class="row">
											<div class="col-xs-12">
											
								<span tooltip="{{row.status}}" class="tool-tip-span text-right" ng-bind="row.piaNo"></span>
											<!-- 
												<input type="text" class="form-control input-sm"
													id="status{{trIndex}}" ng-model="row.status"
													name="status{{trIndex}}" 
													friendly-name="{{ 'Row' + $index + '(status)'}}" disabled="true" /> -->
											</div>
										</div>
									</td>
									
									<td class="width_30">
										<div class="row">
											<div class="col-xs-12">
											
								<span tooltip="{{row.remarks}}" class="tool-tip-span text-right" ng-bind="row.remarks"></span>
											<!-- 
												<input type="text" class="form-control input-sm"
													id="status{{trIndex}}" ng-model="row.status"
													name="status{{trIndex}}" 
													friendly-name="{{ 'Row' + $index + '(status)'}}" disabled="true" /> -->
											</div>
										</div>
									</td>
								
	
								</tr>
								<hr>
									<tr>
									
									<td colspan=1 class="width_1"></td>
									
									<td colspan=1 class="width_40 text-left">Total</th>
									<td colspan=1 class="width_28 text-left"><span tooltip="{{otherpopupTotal}}" class="tool-tip-span text-right" ng-bind="otherpopupTotal | number:3"></span></td>
							    	<td colspan=1 class="width_28 text-left"><span tooltip="{{otherpopupTotalCorrect}}" class="tool-tip-span text-right" ng-bind="otherpopupTotalCorrect | number:3"></span></td>
									
									
									</tr>
								
							</tbody>
						</table>
						
						
					<!-- 	<table>
							<thead>
								<tr>
									<th colspan=1 class="width_1"></th>
									
									<th colspan=1 class="width_40 text-center">Total</th>
									<th colspan=1 class="width_28 text-center"><span tooltip="{{popupTotal}}" class="tool-tip-span text-right" ng-bind="popupTotal"></span></th>
							    	<th colspan=1 class="width_28 text-center"><span tooltip="{{popupTotalCorrect}}" class="tool-tip-span text-right" ng-bind="popupTotalCorrect"></span></th>
										
								</tr>
							</thead>
							
						</table> -->
						 <div class="row">
      <div class="col-md-12">
         <!--  <span>
             <button class="btn btn-success" type="button" data-ng-click="calculateEst(disbursementAlloc.portChargeList)">
            OK
          </button>
        </span> -->
   <span>   
      <button class="btn btn-danger" type="button" ng-click="popupCancel()">Close</button>
        </span> 
          </div></div>
						
						
					
						<!-- /addRow and /removeRow -->
					
					</div>		 
			</div>
		</div> <!-- /row -->
	
	</form>
	<div class="row"><br></div>
  </div>
  <footer class="panel-footer">
   </footer>
</div>