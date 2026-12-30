<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollectionlist">
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel panel-default">

			<%@include file="/views/layout/panel-header.jsp"%>
			<form class="form-horizontal" novalidate>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="col-sm-5 col-md-5 col-lg-5">
								<div class="form-group">
									<label class="col-md-6 control-label"> From Date <span style="color: red;"> *</span> 
									</label>
									<div class="col-md-6">
										<ng-bs3-datepicker data-ng-model="preliminary.lsfromdate"
											id="charter_fromdate" name="charterfromdate"
											date-format="DD/MM/YYYY " />
									</div>
								</div>
							</div>

							<div class="col-sm-5 col-md-5 col-lg-5">
								<div class="form-group">
									<label class="col-md-6 control-label"> To Date <span style="color: red;"> *</span> 
									</label>
									<div class="col-md-6">
										<ng-bs3-datepicker data-ng-model="preliminary.lstodate"
											id="charterto_date" date-format="DD/MM/YYYY " />
									</div>
								</div>
							</div>



						</fieldset>
					</div>
				</div>
			</form>
			<div class="col-md-5"
				style="font-size: 14px; padding: 0; color: red;">
				<span
					style="width: 15px; height: 15px; float: left;"></span>&nbsp;<span>
				<b>	Note </b>:Date based filter will work based on Quotation created date.
				</span><br>



			</div>
			<div class="row text-center">
				<div class="col-sm-4 col-md-4 col-lg-12">
					<div class="form-group">

						 <security:authorize access="hasRole('${form_code}_${view}')">
							<button class="btn btn-success" ng-click="viewReport()">
								<i class="fa fa-search"></i>View Report
							</button>
						</security:authorize>  
						
						

						<button id="exportXl" class="btn btn-primary"
							data-ng-click="export(vesselchar)" type="button">
							<i class="fa fa-print"></i> Export
						</button>
						<a id="ExportAnalysisid" href="filePath/AuditTrailReport.xls"
							download="AuditTrailReport.xls"></a>

						<button class="btn btn-info" type="button" ng-click="reset()">
							<i class="fa fa-undo"></i> Reset
						</button>


					</div>

				</div>
			</div>

			<div class="panel-body float-left padding-0">

				<div class="table-responsive ">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_1"></th>
								<th class="sorting" st-sort="crrquotation">CRR Quotation</th>
								<th class="sorting" st-sort="crrcreatedDt">CRR Created Date</th>
								<th class="sorting" st-sort="quotation">Quotation</th>
								<th class="sorting" st-sort="quotation">Service</th>
								<th class="sorting" st-sort="quotcreateddt">Quotation
									Created Date</th>
								<th class="sorting" st-sort="approvedDate">Customer Approved Date</th>
								<th class="sorting" st-sort="totaldays">Difference in Days</th>
								<th class="sorting" st-sort="crrcreatedby">CRR Created By</th>
								<th class="sorting" st-sort="quotecreatedby">Quotation
									Created By</th>
								

							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objBean in displayedCollection">
								<td></td>
								<td class="sorting ">{{objBean.crrquotation}}</td>
								<td class="sorting ">{{objBean.crrcreatedDt}}</td>
								<td class="sorting ">{{objBean.quotation}}</td>
								<td class="sorting ">{{objBean.sector}}</td>
								<td class="sorting ">{{objBean.quotcreateddt}}</td>
								<td class="sorting ">{{objBean.approvedDate}}</td>
								<td class="sorting ">{{objBean.totaldays}}</td>
								<td class="sorting ">{{objBean.crrcreatedByname}}</td>
								<td class="sorting ">{{objBean.quotecreatedByname}}</td>
								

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

</div>
