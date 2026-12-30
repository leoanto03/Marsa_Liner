<style>
.bgactive {
	background-color: lightblue;
}
</style>

<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
			<div
				class="panel-heading panel-heading-list padding-right-0 padding-left-0">
				<div class="row  m-n">
					<div
						class="col-md-7 padding-right-0 padding-left-0 header-with-breadcrumb font-bold">
						<state-breadcrumbs ng-hide="hideBreadcrumb"></state-breadcrumbs>

					</div>
					<div class="col-md-5 text-right padding-right-0">
						<div class="row m-n">
							<div class="col-md-6  p-l-0 p-r-0 ">
								<input type="text" st-search=""
									class="form-control input-sm p-tb-14 bg-white rounded padder"
									placeholder="Search">
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
		<!-- /panel-heading -->

		<input type="hidden" value="${form_code}" id="form_code_id">

		<div class="panel panel-default">
			<div class="form-body form-horizontal">
				<div class="row m-t-sm">
					<div class="col-sm-12 col-md-3 col-lg-3 ">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label"> Company <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-7">
									<selectivity list="companyList"
										ng-model="pendingAcctData.companyCode"
										property="pendingAcctData.companyCode" id="company_id"
										object="company" name="company_id"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-9 col-lg-9 ">
						<button class="btn btn-primary" type="button" data-ng-click="getJVListUtilClosure()">Search</button>
						<button class="btn btn-info" type="button" data-ng-click="consoildateJV(displayedCollection)" style="background-color: green;">Consolidated JV</button>
						<!-- <button class="btn btn-primary" type="button" ng-disabled="usercheck" data-ng-click="onSubmitpopup(displayedCollection)" style="background-color: firebrick;">Approve</button> -->
					</div>
				</div>
			</div>
		</div>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"></th>
							<th class="sorting width_5" st-sort="jvDraftNumber">JV Draft Number</th>
							<th class="sorting width_7" st-sort="company">Company</th>
							<th class="sorting width_7" st-sort="voyageCode">Voyage</th>
							<th class="sorting width_5" st-sort="boxpol">Port</th>
							<th class="sorting width_5" st-sort="totalbcDebit">JV Amount</th>
							<th class="sorting width_8" st-sort="dataOfIssue">Draft JV Date</th>
							<th class="sorting width_20" st-sort="narration">Narration</th>
							<th class="sorting width_10" st-sort="createdName">Created By</th>
							<th class="sorting width_10" st-sort="dataOfIssue1">Draft JV Created On</th>
							<th class="width_5">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objTranslationItem in displayedCollection">

							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" ng-model="objTranslationItem.isSelected"
									id="isSelected{{trIndex}}"
									ng-click="selectOne($index,displayedCollection)"> <i></i></label>
							</td>
							<td>{{objTranslationItem.jvDraftNumber}}</td>
							<td>{{objTranslationItem.company}}</td>
							<td>{{objTranslationItem.voyageCode}}</td>
							<td>{{objTranslationItem.boxpol}}</td>
							<td>{{objTranslationItem.totalbcDebit}}</td>
							<td>{{objTranslationItem.dataOfIssue}}</td>
							<td>{{objTranslationItem.narration}}</td>
							<td>{{objTranslationItem.createdName}}</td>
							<td>{{objTranslationItem.dataOfIssue1}}</td>
							<td class="td-actions text-center">
								<i class="fa  fa-eye text-success text"
								data-ng-click="PendingJournalVoucher(objTranslationItem.jvDraftNumber,$index)"></i>
								
								<span ng-if="objTranslationItem.urIsDelete=='t'"> <i
									class="fa fa-trash-o text-danger-dker text"
									data-ng-click="deleteRow(objTranslationItem.jvDraftNumber,$index)"></i></span>

								<span ng-if="(userDetails.userId =='E1140'  && userDetails.companyCode=='C0001') || (userDetails.userId =='E1069'  && userDetails.companyCode=='C0001')"> <i
									class="fa fa-trash-o text-danger-dker text"
									data-ng-click="deleteRow(objTranslationItem.jvDraftNumber,$index)"></i></span>
							</td>


						</tr>
					</tbody>
				</table>

			</div>
			<footer class="panel-footer">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>

			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">
						<button class="btn btn-success" ng-click="backToList()"
							type="button">Back To List</button>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>