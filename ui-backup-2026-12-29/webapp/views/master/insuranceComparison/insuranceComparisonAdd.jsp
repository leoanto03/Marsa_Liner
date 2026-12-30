<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
	.ic-side       { padding: 12px; border-radius: 6px; }
	.ic-left       { background: #f7f6fb; border: 1px solid #e0dfe9; }
	.ic-right      { background: #fff8f3; border: 1px solid #f0e0d0; }
	.ic-side h4    { margin-top: 0; padding-bottom: 8px; border-bottom: 1px solid #d8d6e3; }
	.ic-row        { margin-bottom: 8px; }
	.ic-row label  { font-weight: 600; }
	.ic-table th   { background:#7266ba; color:white; font-size:11px; padding:6px; }
	.ic-table td   { padding:4px 6px; font-size:12px; }
	.ic-total td   { font-weight:700; background:#f0eef7; }
	.ic-diff       { padding:12px; background:#e8f7e6; border:1px solid #b6dbb1; border-radius:6px;
	                 font-size:16px; text-align:center; font-weight:bold; }
	.ic-diff.bad   { background:#fbeaea; border-color:#e5b9b9; color:#a33; }
</style>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">

		<form name="icForm" class="form-horizontal" novalidate>
		<div class="panel-body">

			<!-- top metadata -->
			<div class="row ic-row">
				<div class="col-md-6">
					<label class="col-md-4 control-label">Comparison Name<span style="color:red">*</span></label>
					<div class="col-md-8">
						<input type="text" class="form-control input-sm"
						       ng-model="ic.comparisonName" name="comparisonName"
						       validation="required" form-name="icForm" friendly-name="Comparison Name"/>
					</div>
				</div>
				<div class="col-md-6">
					<label class="col-md-4 control-label">Date</label>
					<div class="col-md-8">
						<input type="text" class="form-control input-sm" ng-model="ic.comparisonDate" placeholder="DD/MM/YYYY" />
					</div>
				</div>
			</div>

			<!-- two sides -->
			<div class="row" style="margin-top:15px;">

				<!-- LEFT (current) -->
				<div class="col-md-6">
				<div class="ic-side ic-left">
					<h4>Current Policy</h4>

					<div class="ic-row"><label>Broker</label>
						<selectivity list="vendorList" ng-model="ic.leftBroker" property="ic.leftBroker"></selectivity></div>
					<div class="ic-row"><label>Insurance Company</label>
						<selectivity list="vendorList" ng-model="ic.leftInsuranceCompany" property="ic.leftInsuranceCompany"></selectivity></div>
					<div class="ic-row"><label>
						<input type="checkbox" ng-model="ic.leftIsDirectUnderwriter"/> Direct Underwriter
					</label></div>
					<div class="ic-row" ng-show="!ic.leftIsDirectUnderwriter"><label>Underwriter</label>
						<selectivity list="vendorList" ng-model="ic.leftUnderwriter" property="ic.leftUnderwriter"></selectivity></div>

					<hr/>
					<div class="ic-row">
						<label>War H&amp;M %</label>
						<input type="number" step="0.0001" class="form-control input-sm" ng-model="ic.leftHnmRate" ng-change="recalc()"/>
					</div>
					<div class="ic-row">
						<label>War IV %</label>
						<input type="number" step="0.0001" class="form-control input-sm" ng-model="ic.leftIvRate" ng-change="recalc()"/>
					</div>
					<div class="ic-row">
						<label>War LOH %</label>
						<input type="number" step="0.0001" class="form-control input-sm" ng-model="ic.leftLohRate" ng-change="recalc()"/>
					</div>
					<div class="ic-row">
						<label>NCB % <small style="color:#777;">(basic, default 50)</small></label>
						<input type="number" step="0.01" class="form-control input-sm" ng-model="ic.leftNcbPct" ng-change="recalc()"/>
					</div>
					<div class="ic-row">
						<label>Fleet NCB % <small style="color:#777;">(additional)</small></label>
						<input type="number" step="0.01" class="form-control input-sm" ng-model="ic.leftAddlDisc1" ng-change="recalc()" placeholder="e.g. 15"/>
					</div>
					<div class="ic-row">
						<label>Client Discount %</label>
						<input type="number" step="0.01" class="form-control input-sm" ng-model="ic.leftAddlDisc2" ng-change="recalc()" placeholder="e.g. 15"/>
					</div>
					<div class="ic-row">
						<label>Other Discount %</label>
						<input type="number" step="0.01" class="form-control input-sm" ng-model="ic.leftAddlDisc3" ng-change="recalc()" placeholder="(if any)"/>
					</div>
					<div class="ic-row">
						<label>LOH Days / Deductible Days</label>
						<div style="display:flex; gap:5px;">
							<input type="number" class="form-control input-sm" ng-model="ic.leftLohDays" placeholder="180"/>
							<input type="number" class="form-control input-sm" ng-model="ic.leftLohDeductibleDays" placeholder="3"/>
						</div>
					</div>
					<div class="ic-row">
						<label>Warranties / Remarks</label>
						<textarea class="form-control input-sm" ng-model="ic.leftWarranties" rows="2"></textarea>
					</div>
				</div>
				</div>

				<!-- RIGHT (new offer) -->
				<div class="col-md-6">
				<div class="ic-side ic-right">
					<h4>New Offer</h4>

					<div class="ic-row"><label>Broker</label>
						<selectivity list="vendorList" ng-model="ic.rightBroker" property="ic.rightBroker"></selectivity></div>
					<div class="ic-row"><label>Insurance Company</label>
						<selectivity list="vendorList" ng-model="ic.rightInsuranceCompany" property="ic.rightInsuranceCompany"></selectivity></div>
					<div class="ic-row"><label>
						<input type="checkbox" ng-model="ic.rightIsDirectUnderwriter"/> Direct Underwriter
					</label></div>
					<div class="ic-row" ng-show="!ic.rightIsDirectUnderwriter"><label>Underwriter</label>
						<selectivity list="vendorList" ng-model="ic.rightUnderwriter" property="ic.rightUnderwriter"></selectivity></div>

					<hr/>
					<div class="ic-row">
						<label>War H&amp;M %</label>
						<input type="number" step="0.0001" class="form-control input-sm" ng-model="ic.rightHnmRate" ng-change="recalc()"/>
					</div>
					<div class="ic-row">
						<label>War IV %</label>
						<input type="number" step="0.0001" class="form-control input-sm" ng-model="ic.rightIvRate" ng-change="recalc()"/>
					</div>
					<div class="ic-row">
						<label>War LOH %</label>
						<input type="number" step="0.0001" class="form-control input-sm" ng-model="ic.rightLohRate" ng-change="recalc()"/>
					</div>
					<div class="ic-row">
						<label>NCB % <small style="color:#777;">(basic, default 50)</small></label>
						<input type="number" step="0.01" class="form-control input-sm" ng-model="ic.rightNcbPct" ng-change="recalc()"/>
					</div>
					<div class="ic-row">
						<label>Fleet NCB % <small style="color:#777;">(additional)</small></label>
						<input type="number" step="0.01" class="form-control input-sm" ng-model="ic.rightAddlDisc1" ng-change="recalc()" placeholder="e.g. 15"/>
					</div>
					<div class="ic-row">
						<label>Client Discount %</label>
						<input type="number" step="0.01" class="form-control input-sm" ng-model="ic.rightAddlDisc2" ng-change="recalc()" placeholder="e.g. 15"/>
					</div>
					<div class="ic-row">
						<label>Other Discount %</label>
						<input type="number" step="0.01" class="form-control input-sm" ng-model="ic.rightAddlDisc3" ng-change="recalc()" placeholder="(if any)"/>
					</div>
					<div class="ic-row">
						<label>LOH Days / Deductible Days</label>
						<div style="display:flex; gap:5px;">
							<input type="number" class="form-control input-sm" ng-model="ic.rightLohDays" placeholder="180"/>
							<input type="number" class="form-control input-sm" ng-model="ic.rightLohDeductibleDays" placeholder="3"/>
						</div>
					</div>
					<div class="ic-row">
						<label>Warranties / Remarks</label>
						<textarea class="form-control input-sm" ng-model="ic.rightWarranties" rows="2"></textarea>
					</div>
				</div>
				</div>

			</div>

			<!-- Vessel selection + auto-loaded values -->
			<hr/>
			<h4>Vessels in this comparison</h4>
			<div style="margin-bottom:10px;">
				<button type="button" class="btn btn-sm btn-info" ng-click="pickVessel()" ng-if="!isView">
					<i class="fa fa-plus"></i> Add Vessel
				</button>
				<button type="button" class="btn btn-sm btn-danger" ng-click="removePicked()" ng-if="!isView">
					<i class="fa fa-trash-o"></i> Remove Selected
				</button>
			</div>

			<!-- Mirrors the Excel layout: Q (base), R (post Fleet NCB), S (post Client Disc), T (yearly) -->
			<table class="table table-bordered ic-table">
				<thead>
					<tr>
						<th ng-if="!isView">Sel</th>
						<th>Vessel</th>
						<th>TIV</th>
						<th>H&amp;M</th>
						<th>IV</th>
						<th>LOH/day (L)</th>
						<th>LOH/day (R)</th>
						<th>Left $/mo</th>
						<th>Right $/mo<br/><small>(base after NCB)</small></th>
						<th>after Fleet&nbsp;NCB</th>
						<th>after Client&nbsp;Disc</th>
						<th>Right Yearly</th>
						<th>Remarks</th>
					</tr>
				</thead>
				<tbody>
					<tr ng-repeat="v in ic.vessels track by $index">
						<td ng-if="!isView"><input type="checkbox" ng-model="v.select"/></td>
						<td>{{v.vesselName}}</td>
						<td class="text-right">{{v.tiv | number:0}}</td>
						<td class="text-right">{{v.hnmValue | number:0}}</td>
						<td class="text-right">{{v.ivValue | number:0}}</td>
						<td><input type="number" class="form-control input-sm text-right" ng-model="v.lohDayLeft" ng-change="recalc()" ng-readonly="isView" style="min-width:78px;"/></td>
						<td><input type="number" class="form-control input-sm text-right" ng-model="v.lohDayRight" ng-change="recalc()" ng-readonly="isView" style="min-width:78px;"/></td>
						<td class="text-right">{{v.leftMonthlyUsd | number:0}}</td>
						<td class="text-right">{{v.rightMonthlyBeforeDisc | number:0}}</td>
						<td class="text-right">{{v.rightAfterFleetNcb     | number:0}}</td>
						<td class="text-right">{{v.rightAfterClientDisc   | number:0}}</td>
						<td class="text-right">{{v.rightYearlyUsd         | number:0}}</td>
						<td><input type="text" class="form-control input-sm" ng-model="v.remarks" ng-readonly="isView" placeholder="explanation" style="min-width:120px;"/></td>
					</tr>
					<tr class="ic-total">
						<td ng-if="!isView"></td>
						<td colspan="6" class="text-right">TOTAL</td>
						<td class="text-right">{{totals.leftMonthly       | number:0}}</td>
						<td class="text-right">{{totals.rightBefore       | number:0}}</td>
						<td class="text-right">{{totals.rightAfterFleet   | number:0}}</td>
						<td class="text-right">{{totals.rightAfter        | number:0}}</td>
						<td class="text-right">{{totals.rightYearly       | number:0}}</td>
						<td></td>
					</tr>
				</tbody>
			</table>

			<!-- Risk-related premium -->
			<hr/>
			<label>
				<input type="checkbox" ng-model="ic.riskEnabled" ng-change="recalc()"/>
				<strong>Risk-related Premium (e.g. Gulf of Oman additional premium)</strong>
			</label>
			<div ng-show="ic.riskEnabled" style="margin-top:10px;">
				<div class="row ic-row">
					<div class="col-md-6">
						<label class="col-md-4 control-label">Risk Name</label>
						<div class="col-md-8">
							<input type="text" class="form-control input-sm" ng-model="ic.riskName"
							       placeholder="e.g. Gulf of Oman additional premium"/>
						</div>
					</div>
					<div class="col-md-3">
						<label class="col-md-6 control-label">Current %</label>
						<div class="col-md-6">
							<input type="number" step="0.0001" class="form-control input-sm" ng-model="ic.riskLeftHnmRate" ng-change="recalc()"/>
						</div>
					</div>
					<div class="col-md-3">
						<label class="col-md-6 control-label">New %</label>
						<div class="col-md-6">
							<input type="number" step="0.0001" class="form-control input-sm" ng-model="ic.riskRightHnmRate" ng-change="recalc()"/>
						</div>
					</div>
				</div>
				<table class="table table-bordered ic-table">
					<thead>
						<tr>
							<th ng-if="!isView">Sel</th>
							<th>Vessel</th>
							<th>TIV</th>
							<th>H&amp;M</th>
							<th>IV</th>
							<th>LOH</th>
							<th>Left $/mo</th>
							<th>Right $/mo</th>
						</tr>
					</thead>
					<tbody>
						<tr ng-repeat="r in ic.riskVessels track by $index">
							<td ng-if="!isView"><input type="checkbox" ng-model="r.select"/></td>
							<td>{{r.vesselName}}</td>
							<td class="text-right">{{r.tiv | number:0}}</td>
							<td class="text-right">{{r.hnmValue | number:0}}</td>
							<td class="text-right">{{r.ivValue | number:0}}</td>
							<td class="text-right">{{r.lohValue | number:0}}</td>
							<td class="text-right">{{r.leftMonthlyUsd | number:0}}</td>
							<td class="text-right">{{r.rightMonthlyUsd | number:0}}</td>
						</tr>
						<tr class="ic-total">
							<td ng-if="!isView"></td>
							<td colspan="5" class="text-right">RISK TOTAL</td>
							<td class="text-right">{{totals.riskLeft | number:0}}</td>
							<td class="text-right">{{totals.riskRight | number:0}}</td>
						</tr>
					</tbody>
				</table>
				<div style="margin-top:8px;">
					<button type="button" class="btn btn-sm btn-info" ng-click="pickRiskVessel()" ng-if="!isView">
						<i class="fa fa-plus"></i> Add Risk Vessel
					</button>
					<button type="button" class="btn btn-sm btn-danger" ng-click="removePickedRisk()" ng-if="!isView">
						<i class="fa fa-trash-o"></i> Remove Selected
					</button>
				</div>
			</div>

			<!-- Final summary table (mirrors Excel rows 53+ Final Rate - Orbis / Final Rate - Miller) -->
			<hr/>
			<h4>Final Summary</h4>
			<div class="row">
				<div class="col-md-6">
					<table class="table table-bordered ic-table">
						<thead>
							<tr>
								<th colspan="4" style="background:#7266ba; color:white;">
									Final Rate - {{ic.leftBroker || 'Current Policy'}}
								</th>
							</tr>
							<tr>
								<th>Vessel</th>
								<th class="text-right">USD / Month</th>
								<th class="text-right">Yearly</th>
								<th class="text-right">Insurance Rate</th>
							</tr>
						</thead>
						<tbody>
							<tr ng-repeat="f in finalSummary track by $index">
								<td>{{f.vesselName}}</td>
								<td class="text-right">{{f.leftMonthly | number:0}}</td>
								<td class="text-right">{{f.leftYearly  | number:0}}</td>
								<td class="text-right">{{f.leftRate    | number:4}}%</td>
							</tr>
							<tr class="ic-total">
								<td class="text-right">TOTAL</td>
								<td class="text-right">{{finalTotals.leftMonthly | number:0}}</td>
								<td class="text-right">{{finalTotals.leftYearly  | number:0}}</td>
								<td></td>
							</tr>
						</tbody>
					</table>
				</div>
				<div class="col-md-6">
					<table class="table table-bordered ic-table">
						<thead>
							<tr>
								<th colspan="4" style="background:#934288; color:white;">
									Final Rate - {{ic.rightBroker || 'New Offer'}}
								</th>
							</tr>
							<tr>
								<th>Vessel</th>
								<th class="text-right">USD / Month</th>
								<th class="text-right">Yearly</th>
								<th class="text-right">Insurance Rate</th>
							</tr>
						</thead>
						<tbody>
							<tr ng-repeat="f in finalSummary track by $index">
								<td>{{f.vesselName}}</td>
								<td class="text-right">{{f.rightMonthly | number:0}}</td>
								<td class="text-right">{{f.rightYearly  | number:0}}</td>
								<td class="text-right">{{f.rightRate    | number:4}}%</td>
							</tr>
							<tr class="ic-total">
								<td class="text-right">TOTAL</td>
								<td class="text-right">{{finalTotals.rightMonthly | number:0}}</td>
								<td class="text-right">{{finalTotals.rightYearly  | number:0}}</td>
								<td></td>
							</tr>
						</tbody>
					</table>
				</div>
			</div>
			<small style="color:#777; display:block; margin-top:-6px; margin-bottom:10px;">
				Insurance Rate = USD/Month ÷ (TIV + LOH) — the per-vessel effective cost percentage.
				When the risk-premium block is enabled, that vessel's risk extra is added into USD/Month.
			</small>

			<!-- Diff summary -->
			<hr/>
			<div class="ic-diff" ng-class="{bad: totals.savingPerMonth < 0}">
				<span ng-if="totals.savingPerMonth > 0">
					Save <strong>{{totals.savingPerMonth | number:0}}</strong> USD/month
					(<strong>{{totals.savingPerYear | number:0}}</strong> USD/year)
					by switching to the new offer.
				</span>
				<span ng-if="totals.savingPerMonth < 0">
					The new offer costs <strong>{{-totals.savingPerMonth | number:0}}</strong> USD/month
					(<strong>{{-totals.savingPerYear | number:0}}</strong> USD/year)
					MORE than the current policy.
				</span>
				<span ng-if="totals.savingPerMonth == 0">No difference between the two offers.</span>
			</div>
		</div>

		<div class="form-actions">
			<div class="row">
				<div class="col-md-12 text-center" style="margin-bottom:15px;">
					<button class="btn btn-success" ng-if="!isEdit && !isView" ng-click="save(icForm)">
						<i class="fa fa-save"></i> Save
					</button>
					<button class="btn btn-success" ng-if="isEdit" ng-click="update(icForm)">
						<i class="fa fa-save"></i> Update
					</button>
					<button class="btn btn-danger" ng-click="cancel()" type="button">
						<i class="fa fa-close"></i> {{isView ? 'Back' : 'Cancel'}}
					</button>
				</div>
			</div>
		</div>
		</form>
	</div>
</div>

<!-- Vessel picker dialog -->
<script type="text/ng-template" id="vessel-picker.html">
	<div class="ngdialog-content" style="padding:20px;">
		<h4>Pick Vessel</h4>
		<select class="form-control input-sm" ng-model="picker.vesselCode">
			<option value="">-- Select --</option>
			<option ng-repeat="v in $parent.vesselList" value="{{v.id}}">{{v.text}}</option>
		</select>
		<div style="margin-top:15px; text-align:right;">
			<button class="btn btn-sm btn-success" ng-click="confirmPick()">Add</button>
			<button class="btn btn-sm btn-default" ng-click="closeThisDialog()">Cancel</button>
		</div>
	</div>
</script>
