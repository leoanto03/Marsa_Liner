<style type="text/css">
.nav-justified>li, .nav-tabs.nav-justified>li {
	background-color: #ff4da6;
}
table {
  border: 1px solid black;
  border-collapse: collapse;
}
th, td {
  border-style: ridge;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body" style="font-weight: 600;">
			<form class="form-horizontal" name="costCompletionClosureForm">
				<div class="row">
					<div>
						<h2 style="display: flex; justify-content: space-around;">Pending
							Provisions</h2>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12"
						style="display: block; padding-right: 10%;">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5">Voyage </label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm"
											name="voyageId" id="voyageId" ng-model="costCompl.voyageId"
											disabled friendly-name="voyageId" disabled="disabled" />
									</div>
								</div>

								<div class="form-group">
									<label class="control-label col-md-5">Account Head's
										Posted </label>
									<div class="col-md-6">
										<textarea id="accountHead" name="accountHead" rows="4"
											cols="70" ng-model="costCompl.accountHeadName" disabled></textarea>
										<!-- <input type="text" class="form-control input-sm"
										name="accountHead" id="accountHead"
										ng-model="costCompl.accountHead" disabled
										friendly-name="accountHead" disabled="disabled" /> -->
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4" style="margin-left: 33%;">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5">Account Head </label>
									<div class="col-md-6">
										<selectivity list="acctHeadList" property="costCompl.ahcode"
											id="ahcode" name="ahcode" ng-model="costCompletion.ahcode"
											friendly-name="ahcode" form-name="costCompletionClosureForm"></selectivity>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
				</div>
				<br>
				<div class="panel-body" style="font-weight: 400;">
					<tabset justified="true" class="tab-container"> <tab
						heading="{{objItem.accountHeadName}}"
						ng-repeat="(trIndex, objItem) in costCompl.detailList"
						id="SubTab{{trIndex+1}}">
					<div class="panel-body padding-0">
						<div class="table-responsive ">
							<table
								class="table table-striped table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th colspan=2 class="text-center" style="width: 20%;background-color: #0a0812db !important;">Account
											Head Name</th>
										<th colspan=1 class="text-center" style="width: 5%;background-color: #0a0812db !important;">BC
											Debit</th>
										<th colspan=1 class="text-center" style="width: 5%;background-color: #0a0812db !important;">BC
											Credit</th>
										<th colspan=1 class="text-center" style="width: 5%;background-color: #0a0812db !important;">Balance</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
									<tr style="background-color: lemonchiffon;">
										<td colspan=2 class="text-center" style="width: 10%;">{{objItem.accountHeadName}}</td>
										<td colspan=1 class="text-center" style="width: 5%;">{{objItem.debit}}</td>
										<td colspan=1 class="text-center" style="width: 5%;">{{objItem.credit}}</td>
										<td colspan=1 class="text-center" style="width: 5%;">{{objItem.provision}}</td>
									</tr>
									<tr x-ng-show="showEmptyLabel">
										<td colspan="6" class="text-center">No Records Found</td>
									</tr>
								</tbody>
							</table>
							<table class="table">
								<thead class="dataTables-Main-Head">
									<tr style="background-color: lightseagreen;">
										<th class="text-center" style="width: 8%;font-weight: 500 !important;font-style: italic;">Port</th>
										<th class="text-center" style="width: 15%;font-weight: 500 !important;font-style: italic;">Sailing Date</th>
										<th class="text-center" style="width: 5%;font-weight: 500 !important;font-style: italic;">Debit</th>
										<th class="text-center" style="width: 5%;font-weight: 500 !important;font-style: italic;">Credit</th>
										<th class="text-center" style="width: 5%;font-weight: 500 !important;font-style: italic;">Balance</th>
										<th class="text-center" style="width: 2%;font-weight: 500 !important;font-style: italic;" ng-if="!mergecol">Actions</th>
										<th colspan=2 class="text-center" style="width: 2%;font-weight: 500 !important;font-style: italic;" ng-if="mergecol">Actions</th>
									</tr>
								</thead>
								<tbody data-ng-repeat="(trxIndex, objSubItem) in objItem.subdetailList">
									<tr>
										<td class="text-center" style="width: 8%;">{{objSubItem.port}}</td>
										<td class="text-center" style="width: 15%;">{{objSubItem.saildate}}</td>
										<td class="text-center" style="width: 5%;">{{objSubItem.debit}}</td>
										<td class="text-center" style="width: 5%;">{{objSubItem.credit}}</td>
										<td class="text-center" style="width: 5%;">{{objSubItem.provision}}</td>
										<td class="td-actions text-center" style="width: 2%;" ng-if="!mergecol">
											<span style="position: absolute; padding-left: 1%;"> <i
												data-ng-class="!objSubItem.subListStatus ? 'glyphicon glyphicon-plus' : 'glyphicon glyphicon-minus' "
												data-ng-click="toggleTable(trIndex, objItem, trxIndex, objSubItem)"
												style="color: royalblue !important; margin-top: 10%;"></i>
										</span>
										</td>
										<td colspan=2 class="td-actions text-center" style="width: 2%;" ng-if="mergecol">
											<span style="position: absolute; padding-left: 1%;"> <i
												data-ng-class="!objSubItem.subListStatus ? 'glyphicon glyphicon-plus' : 'glyphicon glyphicon-minus' "
												data-ng-click="toggleTable(trIndex, objItem, trxIndex, objSubItem)"
												style="color: royalblue !important; margin-top: 10%;"></i>
										</span>
										</td>
									</tr>
									<tr style="background-color: yellow;" data-ng-if="objSubItem.subListStatus"> 
										<th colspan=1 class="text-center" style="width: 5%;font-weight: 500 !important;font-style: italic;">Dr.
											Acct Head of Original</th>
										<th colspan=1 class="text-center" style="width: 15%;font-weight: 500 !important;font-style: italic;" ng-if="!others">Original Narration</th>
										<th colspan=1 class="text-center" style="width: 15%;font-weight: 500 !important;font-style: italic;" ng-if="others">Provide Opp. Acc. head for JV Posting</th>
										<th colspan=2 class="text-center" style="width: 15%;font-weight: 500 !important;font-style: italic;">Remarks</th>
										<th colspan=1 class="text-center" style="width: 5%;font-weight: 500 !important;font-style: italic;">Balance</th>
										<th colspan=1 class="text-center" style="width: 10%;font-weight: 500 !important;font-style: italic;" ng-if="!nonjv">JV Date</th>
										<th colspan=2 class="text-center" style="width: 10%;font-weight: 500 !important;font-style: italic;" ng-if="nonjv">Draft JV</th>
										<th class="text-center" ng-if="!nonjv"></th>
									</tr>
									<tr data-ng-if="objSubItem.subListStatus"
										data-ng-repeat="(brkIndex, objBrkItem) in objSubItem.breakUpList" style="background-color: lavender;">
											<td colspan=1 class="td-actions text-center"
											style="width: 5%;vertical-align: middle;"> 
											<select class="form-control input-sm" ng-model="objBrkItem.oppAcctHead" 
														ng-options="sup.id as sup.text for sup in objSubItem.oppAcctHeadList" id="oppAcctName{{brkIndex}}" 
														ng-blur="fetchDetails(trIndex, objItem,trxIndex, objSubItem,brkIndex, objBrkItem)"></select>
											</td>
										<td colspan=1 class="td-actions text-center"
											style="width: 5%;vertical-align: middle;" ng-if="!others">{{objBrkItem.narration}}</td>
										<td colspan=1 class="text-center"
											style="width: 5%; vertical-align: middle;"
											ng-if="others">
											<div class="col-md-24">
													<input type="text"
														class="form-control input-sm   text-left"
														name="oppAcctHead{{brkIndex}}" id="oppAcctHead{{brkIndex}}"
														ng-model="objBrkItem.oppAcctHead1" placeholder='Provide the Account Head Here' />
											</div>
										</td>
										<td colspan=2 style="vertical-align: middle;" class="text-center">
											<div class="col-md-24">
												<textarea id="remarks{{brkIndex}}"
													name="remarks{{brkIndex}}" rows="1" cols="75"
													style="padding-top: 1%;" ng-model="objBrkItem.remarks"></textarea>
											</div>
										</td>
										<td colspan=1 class="td-actions text-center" style="width: 5%;vertical-align: middle;">{{objBrkItem.provision}}
										<span style="position: absolute;"> <i
												class="fa fa-info-circle text-primary"
												ng-if="objItem.accountHead == '20050002' || objItem.accountHead == '20050005' || objItem.accountHead == '20050001'"
												style="cursor: pointer; position: absolute; margin-left: 0.5%; margin-top: 0.3%;"
												ng-click="breakUP(trIndex, objItem, trxIndex, objSubItem,brkIndex, objBrkItem)"
												data-toggle="tooltip" data-original-title="Break-up" tooltip></i> </span> </td>
										<td colspan=2 class="td-actions text-center" style="width: 2%;vertical-align: middle;" ng-if = "objBrkItem.draftjv != '-'">
										<!-- <span>{{objBrkItem.draftjv}}</span> -->
										<span><a ng-click="viewJv(objBrkItem.draftjv)"> 
		                                <span tooltip="{{objBrkItem.draftjv}}" class="tool-tip-span font-blue">{{objBrkItem.draftjv}}</span>
		                                </a></span>
										</td>
										<td colspan=1 class="text-center" style="width: 10%;vertical-align: middle;" ng-if = "objBrkItem.draftjv == '-'">
											<div class="col-md-24">
												<div class="input-group input-append date"
													id="jvdate{{brkIndex}}">
													<input type="text"
														class="form-control input-sm   text-left"
														name="jvDate{{brkIndex}}" id="jvDateVal{{brkIndex}}"
														ng-model="objBrkItem.jvDate" placeholder='dd/mm/yyyy' />
													<span class="input-group-addon add-on"> <span
														class="glyphicon glyphicon-calendar"></span>
													</span>
												</div>
											</div>
										</td>
										<td colspan=1 class="td-actions text-center" style="width: 2%;vertical-align: middle;" ng-if = "objBrkItem.draftjv == '-'"><security:authorize
												access="hasRole('F3823_${advice}')">
												<!-- Sathiya Local - F3819  /////  LIVE - F3823-->
												<span>
													<button class="btn btn-primary"
														ng-click="closeProvision(trIndex, objItem, trxIndex, objSubItem,brkIndex,objBrkItem)"
														style="background-color: forestgreen !important;">
														<i class="fa fa-times-circle" data-toggle="tooltip"
															data-original-title="Close Provision" tooltip></i>
													</button>
												</span>
											</security:authorize> <span>
												<button class="btn btn-primary"
													ng-click="saveRemarks(trIndex, objItem, trxIndex, objSubItem,brkIndex,objBrkItem)"
													style="background-color: royalblue !important;">
													<i class="fa fa-save" data-toggle="tooltip"
														data-original-title="Save Remarks" tooltip></i>
												</button>
										</span></td>										
									</tr>
								</tbody>
							</table>
						</div>
					</div>
					</tab> </tabset>
				</div>
			</form>
		</div>

	</div>
</div>
<div class="LoadingIndicator" style="display: none;">
	<div id="loading-bar-spinner">
		<div class="cg-busy-default-sign">
			<div class="cg-busy-default-spinner">
				<div class="bar1"></div>
				<div class="bar2"></div>
				<div class="bar3"></div>
				<div class="bar4"></div>
				<div class="bar5"></div>
				<div class="bar6"></div>
				<div class="bar7"></div>
				<div class="bar8"></div>
				<div class="bar9"></div>
				<div class="bar10"></div>
				<div class="bar11"></div>
				<div class="bar12"></div>
			</div>
			<div class="cg-busy-default-text ng-binding">Loading...</div>
		</div>
	</div>
</div>
<script type="text/ng-template" id="breakUpTemplate">
 <style>
 .ngdialog-overlay{
 
 }
 .ngdialog{
    z-index: 1000;
 }
.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 25%;
    width: 47%;
    position: inherit;
    top: 15%;
    left: 50%;
    margin: 0 auto;
}
</style>
<div class="wrapper-md">
<div class="panel-body float-left padding-0" style="display: flex;" >
	<form name="breakUpTemplate" class="form-horizontal" novalidate>	
		<div class="row">
	  		<div class="col-sm-12">
				<div class="table-responsive clear" style="overflow: auto; max-height: 60vh; width: 100%; border: 4px solid #ddd; padding: 10px;">
						<table class="table table-striped b-t b-light">
							<thead>
								<tr   >
								
									<th colspan=1 class="width_1"></th>									
									<th colspan=1 class="width_40 text-center">Port Cost Type</th>
									<th colspan=1 class="width_28 text-center">Amount</th>
										
								</tr>
							</thead>
							<tbody >
								<tr ng-repeat="(trIndex, row) in  subCostCompl.breakUpList">
									<td class="width_1"><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="row.select" ng-change="calculateEstPopup(subCostCompl.breakUpList,subCostCompl.ind,subCostCompl.rowindex,subCostCompl.portrowindex,trIndex)"><i></i></label></td>
									<td class="width_30">
										<div class="row"> 
											<div class="col-xs-12">
											  <span tooltip="{{row.chargetype}}" class="tool-tip-span text-right" ng-bind="row.chargetype"></span>
											</div>
										</div>
									</td>						      	
									<td class="width_30">
										<div class="row">
											<div class="col-xs-12">
				            <span tooltip="{{row.bcamount}}" class="tool-tip-span text-right" ng-bind="row.bcamount"></span>
											</div>
										</div>
									</td>	
								</tr>
								<hr>
									<tr>
									
									<td colspan=1 class="width_1"></td>
									
									<td colspan=1 class="width_40 text-left">Total</th>
									<td colspan=1 class="width_28 text-left"><span tooltip="{{popupTotal}}" class="tool-tip-span text-right" ng-bind="popupTotal"></span></td>									
									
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
  </div
</div>
</script>