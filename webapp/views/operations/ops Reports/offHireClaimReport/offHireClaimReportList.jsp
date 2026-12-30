<style>
.brk {
	width: 120px;
	display: block;
	word-break: break-all;
}

.active {
	color: green !important;
}

.inactive {
	color: red !important;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a>Ops Reports</a></li>
				<li><a x-ui-sref="app.operations.voyage.offHireClaimReport">Vessel
						Technical Incident Summary Report</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<div class="form-horizontal" name="OffHireForm">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">
									<selectivity list="vesselList"
										property="offHireClaimReport.vesselCode" id="vessel_code"
										ng-model="offHireClaimReport.vesselCode"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">
									<selectivity list="voyageList"
										property="offHireClaimReport.voyageCode" id="voyage_code"
										ng-model="offHireClaimReport.voyageCode"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label for="from_date" class="control-label col-md-5">From
									Date </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="offHireClaimReport.validFrom"
										date-format="DD/MM/YYYY" id="from_date" />

								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label for="to_date" class="control-label col-md-5">To
									Date </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="offHireClaimReport.validTo"
										date-format="DD/MM/YYYY" id="to_date" />
								</div>
							</div>
						</fieldset>
					</div>
					
					<!-- <div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Port</label>
								<div class="col-md-7">
								
								<select ng-model="offHireClaimReport.portCode"
									multiple="multiple" id="portListDropdown" name="portList"
									ng-options="option.id as option.text for option in portList">
								</select>
								</div>
							</div>

						</fieldset>
					</div> -->
				<!-- 	<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Sector</label>
								<div class="col-md-7">
									<selectivity list="sectorList"
										property="offHireClaimReport.sectorCode" id="sector_code"
										ng-model="offHireClaimReport.sectorCode"></selectivity>
								</div>
							</div>
						</fieldset>
					</div> -->

					<!-- <div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset></fieldset>
					</div> -->

					<!-- <div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label for="from_date" class="control-label col-md-5">From
									Date </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="offHireClaimReport.fromDate"
										date-format="DD/MM/YYYY" id="from_date" />

								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label for="to_date" class="control-label col-md-5">To
									Date </label>
								<div class="col-md-7">
									<ng-bs3-datepicker data-ng-model="offHireClaimReport.toDate"
										date-format="DD/MM/YYYY" id="to_date" />
								</div>
							</div>
						</fieldset>
					</div> -->
				</div>
			</div>

			<div align="center">
				<div class="row panel-body">
					<div class="col-md-12 ">
						<!-- <button class="btn btn-primary" type="button" data-ng-click="export();">
								<i class="fa fa-files-o"></i> Export
							</button> -->
						<%-- <security:authorize access="hasRole('${form_code}_${approve}')"> --%>
						<button type="button" class="btn btn-success btn-m"
							ng-disabled="offHireClaimReport.isCheckOpt"
							ng-click="export(offHireClaimReport)"
							style="background-color: #00cdc9; border-color: #00cdc9;">
							<i class="fa fa fa-file-excel-o zoom"></i> Export Excel
						</button>
						<%-- </security:authorize> --%>
						<button class="btn btn-info" type="button" data-ng-click="reset()">
							<i class="fa fa-undo"></i> Reset
						</button>

						<a id="tbOffHireClaimReportExcelExport" style="display: none"
							href={{offHireClaimReport.filePath}}
							download={{reStowCostbudgetApprove.fileName}}></a>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>

<div class="panel panel-default panel-default-list"
	st-table="displayedCollection" st-safe-src="rowCollection">
	<div class="panel-heading panel-heading-list  font-bold">
		<%@include file="/views/layout/panel-header.jsp"%>
	</div>


	<div class="panel-body float-left padding-0">
		<br> <span style="color: red;"> &nbsp;&nbsp;&nbsp; => <b>GREEN</b>
			- Is Approved, <b>RED</b> - Is Rejected
		</span><br> <br>
		<div class="table-responsive ">
			<table class="table table-striped table-hover dataTable no-footer">
				<thead class="dataTables-Main-Head">
					<tr>
						<th class="width_1"><label class="i-checks m-b-none">
								<input type="checkbox" name="post[]"> <i></i>
						</label></th>
						<th class="sorting width_8" st-sort="claimNo">Off Hire Claim No</th>
						<th class="sorting width_8" st-sort="vesselCode">Vessel</th>
						<!-- <th class="sorting width_8" st-sort="vesselIssue">Vessel
							Issue</th> -->
						<th class="sorting width_8" st-sort="voyageCode">Voyage</th>
						<th class="sorting width_8" st-sort="portCode">Port Code</th>
						<th class="sorting width_10" st-sort="validFrom">Off Hire
							From</th>
						<th class="sorting width_10" st-sort="validTo">Off Hire To</th>
						<th class="sorting width_10" st-sort="totalLost">Stoppage</th>
						<th class="sorting width_10" st-sort="offHireAmt">Total OFF HIRE AMT (USD)</th>
						<th class="sorting width_10" st-sort="ttlCost">SPEED UP COST FOR RECOVERY (USD)</th>
						<th class="sorting width_10" st-sort="ownerApproved">OWNERS
							APPROVED</th>
						<th class="sorting width_8" st-sort="action">Action</th>
					</tr>
				</thead>
				<tbody class="dataTables-Main-Body">
					<tr ng-repeat="objOffHireClaimReportItem in displayedCollection">
						<td><label class="i-checks m-b-none"> <input
								type="checkbox" name="post[]"> <i></i>
						</label></td>
						<td class="text-left"
							data-ng-class="{active:objOffHireClaimReportItem.ownerApproved=='Yes'}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved=='Yes'"><a
							ng-click="onView(objOffHireClaimReportItem.offclaimNo,$index)">
								<span tooltip="{{objOffHireClaimReportItem.offclaimNo}}"
								class="tool-tip-span font-blue">{{objOffHireClaimReportItem.offclaimNo}}</span>
						</a></td>

						<td class="text-left"
							data-ng-class="{inactive:(objOffHireClaimReportItem.ownerApproved =='No')}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved =='No'"><a
							ng-click="onView(objOffHireClaimReportItem.offclaimNo,$index)">
								<span tooltip="{{objOffHireClaimReportItem.offclaimNo}}"
								class="tool-tip-span font-blue">{{objOffHireClaimReportItem.offclaimNo}}</span>
						</a></td>

						<td class="text-left"
							data-ng-class="{active:objOffHireClaimReportItem.ownerApproved=='Yes'}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved=='Yes'">{{objOffHireClaimReportItem.vesselCode}}</td>
						<td class="text-left"
							data-ng-class="{inactive:(objOffHireClaimReportItem.ownerApproved =='No')}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved =='No'">{{objOffHireClaimReportItem.vesselCode}}</td>

						<!-- <td>{{objOffHireClaimReportItem.vesselIssue}}</td> -->
						<td class="text-left"
							data-ng-class="{active:objOffHireClaimReportItem.ownerApproved=='Yes'}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved=='Yes'">{{objOffHireClaimReportItem.voyageCode}}</td>
						<td class="text-left"
							data-ng-class="{inactive:(objOffHireClaimReportItem.ownerApproved =='No')}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved =='No'">{{objOffHireClaimReportItem.voyageCode}}</td>

						<td class="text-left"
							data-ng-class="{active:objOffHireClaimReportItem.ownerApproved=='Yes'}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved=='Yes'">{{objOffHireClaimReportItem.portCode}}</td>
						<td class="text-left"
							data-ng-class="{inactive:(objOffHireClaimReportItem.ownerApproved =='No')}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved =='No'">{{objOffHireClaimReportItem.portCode}}</td>

						<td class="text-left"
							data-ng-class="{active:objOffHireClaimReportItem.ownerApproved=='Yes'}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved=='Yes'">{{objOffHireClaimReportItem.validFrom}}</td>
						<td class="text-left"
							data-ng-class="{inactive:(objOffHireClaimReportItem.ownerApproved =='No')}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved =='No'">{{objOffHireClaimReportItem.validFrom}}</td>

						<td class="text-left"
							data-ng-class="{active:objOffHireClaimReportItem.ownerApproved=='Yes'}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved=='Yes'">{{objOffHireClaimReportItem.validTo}}</td>
						<td class="text-left"
							data-ng-class="{inactive:(objOffHireClaimReportItem.ownerApproved =='No')}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved =='No'">{{objOffHireClaimReportItem.validTo}}</td>

						<td class="text-left"
							data-ng-class="{active:objOffHireClaimReportItem.ownerApproved=='Yes'}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved=='Yes'">{{objOffHireClaimReportItem.totalLost}}</td>
						<td class="text-left"
							data-ng-class="{inactive:(objOffHireClaimReportItem.ownerApproved =='No')}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved =='No'">{{objOffHireClaimReportItem.totalLost}}</td>

						<td class="text-left"
							data-ng-class="{active:objOffHireClaimReportItem.ownerApproved=='Yes'}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved=='Yes'">{{objOffHireClaimReportItem.totaloffHireAmt}}</td>
						<td class="text-left"
							data-ng-class="{inactive:(objOffHireClaimReportItem.ownerApproved =='No')}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved =='No'">{{objOffHireClaimReportItem.totaloffHireAmt}}</td>

						<td class="text-left"
							data-ng-class="{active:objOffHireClaimReportItem.ownerApproved=='Yes'}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved=='Yes'">{{objOffHireClaimReportItem.costForRecovery}}</td>
						<td class="text-left"
							data-ng-class="{inactive:(objOffHireClaimReportItem.ownerApproved =='No')}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved =='No'">{{objOffHireClaimReportItem.costForRecovery}}</td>

						<td class="text-left"
							data-ng-class="{active:objOffHireClaimReportItem.ownerApproved=='Yes'}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved=='Yes'">{{objOffHireClaimReportItem.ownerApproved}}</td>
						<td class="text-left"
							data-ng-class="{inactive:(objOffHireClaimReportItem.ownerApproved =='No')}"
							data-ng-if="objOffHireClaimReportItem.ownerApproved =='No'">{{objOffHireClaimReportItem.ownerApproved}}</td>

						<td class=" td-actions text-center"><span> <i
								class="fa  fa-pencil text-success text"
								data-ng-click="editRow(objOffHireClaimReportItem.offclaimNo,$index)"></i>
						</span> <span> <i class="fa fa-trash-o text-danger-dker text"
								data-ng-click="deleteRow(objOffHireClaimReportItem.offclaimNo,$index)"></i>
						</span></td>
					</tr>
				</tbody>
			</table>
		</div>
		<footer class="panel-footer">
			<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
		</footer>
	</div>
</div>