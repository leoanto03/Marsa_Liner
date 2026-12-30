<div class="panel-body float-left padding-0" >
	<form name="breakUpTemplate" class="form-horizontal" novalidate>	
		<div class="row">
	  		<div class="col-sm-12">
				<div class="table-responsive clear">
						<table class="table table-striped b-t b-light">
							<thead>
								<tr   >
								
									<th colspan=1 class="width_1"><label class="i-checks m-b-none"> <input
											type="checkbox"     ng-model="selectAll" ng-click="seldel(subCostCompl.breakUpList,selectAll)"
											  ><i></i></label></th>
									
									
									<th colspan=1 class="width_40 text-center">Port Cost Type</th>
									<th colspan=1 class="width_28 text-center">Amount</th>
										
								</tr>
							</thead>
							<tbody >
								<tr ng-repeat="(trIndex, row) in  subCostCompl.breakUpList">
									<td class="width_1"><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="row.select" ng-change="calculateEstPopup(disbursementAlloc.portChargeList)"><i></i></label></td>
									<td class="width_30">
										<div class="row"> 
											<div class="col-xs-12">
											  <span tooltip="{{row.chargeType}}" class="tool-tip-span text-right" ng-bind="row.chargeType"></span>
											</div>
										</div>
									</td>						      	
									<td class="width_30">
										<div class="row">
											<div class="col-xs-12">
				            <span tooltip="{{row.bcAmount}}" class="tool-tip-span text-right" ng-bind="row.bcAmount"></span>
											</div>
										</div>
									</td>	
								</tr>
								<hr>
									<tr>
									
									<td colspan=1 class="width_1"></td>
									
									<td colspan=1 class="width_40 text-left">Total</th>
									<td colspan=1 class="width_28 text-left"><span tooltip="{{popupTotal}}" class="tool-tip-span text-right" ng-bind="popupTotal"></span></td>
							    	<td colspan=1 class="width_28 text-left"><span tooltip="{{popupTotalCorrect}}" class="tool-tip-span text-right" ng-bind="popupTotalCorrect"></span></td>
									
									
									</tr>
								
							</tbody>
						</table>
						 <div class="row">
      <div class="col-md-12">
     <span>   
      <button class="btn btn-danger" type="button" ng-click="popupCancel()">Close</button>
        </span> 
          </div>
      </div>
			</div>		 
			</div>
		</div> 
	</form>
	<div class="row"><br></div>
  </div>