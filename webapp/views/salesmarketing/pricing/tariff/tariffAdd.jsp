<style>
.ui-select-bootstrap .pull-left {
	float: left !important;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="quotationForm" class="form-horizontal" novalidate>
				<div class="" ng-repeat="(tIndex, table) in quotation.charges">
					<table class="table table-striped b-t b-light">
						<tr>
							<th colspan=1 class="width_1 text-center"></th>
<!-- 							<th colspan=1 class="width_10 text-center">Terms Of Shipment</th> -->
<!-- 							<th colspan=1 class="width_10 text-center">SERVICE</th> -->
							<th colspan=1 class="width_9 text-center">POL</th>
							<th colspan=1 class=" width_9 text-center">POD</th>
<!-- 							<th colspan=1 class=" width_10 text-center">PAYER</th> -->
<!-- 							<th colspan=1 class="width_9 text-center">PAYMENT CENTER</th> -->
							<th colspan=1 class="width_13 text-center">VALID FROM</th>
							<th colspan=1 class="width_13 text-center">VALID TILL</th>
<!-- 							<th colspan=1 class="width_1 text-center" ng-if="companydetails.text!='C0001'">T/S</th> -->
							<!-- 	<th colspan=1 class="width_10 text-center">SLOTLOSS(%)</th> -->
							<!-- <th colspan=1 class="width_12 text-center">Remarks</th> -->
							<th colspan=1 class="width_1"></th>
							<th colspan=1 class="width_1"></th>
						</tr>
						<tbody ng-repeat="(trIndex, row) in table.chargesDetails"
							ng-controller="TarifftableCtrl">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"
										ng-disabled="row.disabled"> <i></i>
								</label></td>
								<td class=" width_9"><selectivity list="row.portList"
										property="row.pol" id="pol{{trIndex}}" ng-model="row.pol"
										validation="required" name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pol)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity></td>
								<td class=" width_9"><selectivity list="row.portList"
										property="row.pod" id="pod{{trIndex}}" ng-model="row.pod"
										validation="required" name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Pod)'}}"
										form-name="quotationForm" disabled="row.disabled"></selectivity></td>
								<td class=" width_10">
									<div class="input-group input-append date"
										id="subValidfromDate{{trIndex}}">
										<input type="text" class="form-control input-sm"
											name="subValidfrom{{trIndex}}" id="subValidfrom{{trIndex}}" friendly-name="{{ 'Row' + ($index+1) + '(VALID FROM)'}}"
											ng-model="row.subValidfroms" placeholder='dd/mm/yyyy' validation="date_picker"
											ng-disabled="row.disabled" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</td>
								<td class=" width_10">
									<div class="input-group input-append date"
										id="subValidToDate{{trIndex}}">
										<input type="text" class="form-control input-sm"
											name="subValidTo{{trIndex}}" id="subValidTo{{trIndex}}" friendly-name="{{ 'Row' + ($index+1) + '(VALID TILL)'}}"
											ng-model="row.subValidTos" placeholder='dd/mm/yyyy'  validation="date_picker"/> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</td>
								<td class=" width_1" >
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										data-toggle="tooltip" title="Charges">
										<i class="fa fa-bolt"></i>
									</button>
								</td>
								<td class=" width_1">
									<button ng-click="copyQuot(trIndex,row)" ng-if="trIndex!=0"
										class="btn btn-sm  btn-primary" type="button"
										data-toggle="tooltip" title="Copy" ng-disabled="row.disabled">
										<i class="fa fa-copyright"></i>
									</button>
								</td>
							</tr>
							<tr>
	
          
          
             
          
          
							</tr>
							
							
							<tr>
	
          
							</tr>

							<tr>
								<td colspan="7">
									<div id="handsondiv{{trIndex}}" style="display: none"
										ng-show="addindex==trIndex">
										<div
											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handson{{trIndex}}" class="handsontable"></div>
										</div>
									</div>
								</td>
								<td colspan="5">
									<div id="handsonprevdiv{{trIndex}}" style="display: none"
										ng-show="addindex==trIndex">
										<div
											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handsonPrev{{trIndex}}" class="handsontable"></div>
										</div>
									</div>
								</td>
							</tr>
						</tbody>
					</table>
					<button ng-click="addRow(table)" class="btn btn-sm btn-info"
						ng-disabled="subForm.$invalid" type="button">
						<i class="fa fa-plus"></i>
					</button>
					<button ng-click="removeRow(table)" class="btn btn-sm btn-danger"
						ng-disabled="userForm{{$index}}.$invalid" type="button">
						<i class="fa  fa-trash-o"></i>
					</button>
				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button" ng-if="!edit"
											ng-click="submit(quotationForm,quotation)" id="quotationsave">
											<i class="fa fa-save"></i> Save
										</button>
										<button class="btn btn-success" type="button" ng-if="edit"
											ng-click="submitupdate(quotationForm,quotation)">
											<i class="fa fa-save"></i> Update
										</button>
										<button class="btn btn-danger" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i> Back
										</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
<!-- 	<div class="row"> -->
<!-- 		<div class="col-sm-12 col-md-12 col-lg-12"> -->
<!-- 			<span class="padding-left-10"> <a -->
<!-- 				class="btn btn-primary btn-sm" data-ng-click="algorithmView()"> -->
<!-- 					Algorithm </a> -->
<!-- 			</span> -->
<!-- 		</div> -->
<!-- 	</div> -->
</div>
<script type="text/ng-template" id="algorithmModal">
<div class="modal-header"> Quotation Algorithm </div>
<div class="row">
<div class="width_90 m-n-auto">
	<iframe title='Quotation Algorithm' class='' 
        width='625' height='500' src='assets/algorithm_Docs/Quotation_Algorithm.pdf'
         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script>
