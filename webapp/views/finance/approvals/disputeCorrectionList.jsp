
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id" />

		<div class="panel panel-default">












			<div class="form-body form-horizontal">
				<div class="row m-t-sm">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<!-- 					<div class="col-sm-3 col-md-3 col-lg-3"> -->
						<fieldset>
							<fieldset>




								<div class="form-group">
									<label class="col-md-5 control-label  vessel-text">Status</label>
									<div class="col-md-6">
										<selectivity list="statusListNew" property="objsoa.status"
											id="status"></selectivity>
									</div>
								</div>

							</fieldset>
						</fieldset>
						<!-- 					</div> -->
					</div>



					<div class="col-sm-12 col-md-4 col-lg-4 "
						ng-if="objsoa.userId =='M001' || objsoa.userId =='E294' || objsoa.userId =='E1419' || objsoa.userId =='E312' ||  objsoa.userId =='E365' || objsoa.userId =='E231' || objsoa.userId =='E1226' || objsoa.userId =='E1255'">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label vessel-text">
									Department </label>
								<div class="col-md-6">
									<selectivity list="departmentList" name="department"
										property="objsoa.department" id="department"
										object="department"></selectivity>
								</div>
							</div>


						</fieldset>
					</div>


					<div class="col-sm-12 col-md-4 col-lg-4 ">

						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label vessel-text">
									Created By </label>
								<div class="col-md-6">
									<selectivity list="createdByList" name="createdBy"
										property="objsoa.createdBy" id="createdBy" object="createdBy"></selectivity>
								</div>
							</div>


						</fieldset>
					</div>
				</div>


				<div class="row m-t-sm">
					<div align="center">

						<div class="col-md-12 ">




							<button class="btn btn-success" type="button"
								data-ng-click="search(objsoa);">
								<i class="fa fa-search"></i> Search
							</button>





							<button id="exportXl" class="btn btn-primary"
								data-ng-click="excelNew(objsoa);" type="button">
								<i class="fa fa-print"></i> Export Excel
							</button>

						</div>


					</div>

				</div>



			</div>








			<div class="panel-body float-left padding-0"
				style="overflow-x: scroll; max-width: 100%;">
				<div class="table-responsive ">

					<table class="table table-striped table-hover dataTable no-footer"
						style="width: 1598px; max-width: 100%;">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="sorting" st-sort="disputeId">Dispute Id</th>
								<th class="sorting" st-sort="customer">Customer</th>
								<th class="sorting" st-sort="payer">Payer Name</th>
								<th class="sorting" st-sort="transactionNo">Transaction No</th>
								<th class="sorting" st-sort="transactionDate1">Trasaction Dt</th>
								<th class="sorting" st-sort="tcAmount">TOTAL(USD)</th>
								<th class="sorting" st-sort="voyageCode">Voyage</th>
								<th class="sorting" st-sort="pol">POL</th>
								<th class="sorting" st-sort="pod">POD</th>
								<th class="sorting" st-sort="sailingDate1">Sailing Dt</th>
								<th class="sorting" st-sort="ageInDays">Ageing Days</th>

								<th class="sorting" st-sort="department">Department</th>
								<th class="sorting" st-sort="createdBy">Created By</th>
								<th class="sorting" st-sort="status">Status</th>
								<th class="sorting" st-sort="status">Pending Days</th>
								<th class="sorting" st-sort="disputeId">CN Type</th>
								<th class="sorting" st-sort="disputeId">Query</th>
								<th class="sorting" st-sort="disputeId">Remarks</th>

								<th>Action</th>
							</tr>



						</thead>
						<tbody data-ng-repeat="objTranslationItem in displayedCollection ">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">

								<td data-ng-bind="objTranslationItem.disputeId"></td>
								<td data-ng-bind="objTranslationItem.customer"></td>
								<td data-ng-bind="objTranslationItem.payer"></td>
								<td data-ng-bind="objTranslationItem.transactionNo"></td>
								<td data-ng-bind="objTranslationItem.transactionDate"></td>
								<td data-ng-bind="objTranslationItem.bcAmount"></td>
								<td data-ng-bind="objTranslationItem.voyageCode"></td>
								<td data-ng-bind="objTranslationItem.pol"></td>
								<td data-ng-bind="objTranslationItem.pod"></td>
								<td data-ng-bind="objTranslationItem.sailingDate"></td>
								<td data-ng-bind="objTranslationItem.ageInDays"></td>





								<td class="sorting" ng-if="objTranslationItem.deptFlag==true"><a
									ng-click="view(objTranslationItem.transactionNo)"> <span
										tooltip="{{objTranslationItem.department}}"
										class="tool-tip-span font-blue">
											{{objTranslationItem.department}}</span></a></td>

								<td ng-if="objTranslationItem.deptFlag!=true"
									data-ng-bind="objTranslationItem.department"></td>
								<td data-ng-bind="objTranslationItem.createdby"></td>
								<td data-ng-bind="objTranslationItem.status"></td>

								<td style="color: red;"
									ng-if="objTranslationItem.pendingDays.toString().length==2  && objTranslationItem.pendingDaysFlag =='N'">{{objTranslationItem.pendingDays}}</td>
								<td style="color: red;"
									ng-if="objTranslationItem.pendingDays.toString().length==1  && objTranslationItem.pendingDaysFlag=='N'">0{{objTranslationItem.pendingDays}}</td>

								<td style="color: forestgreen;"
									ng-if="objTranslationItem.pendingDays.toString().length==2  && objTranslationItem.pendingDaysFlag=='Y'">{{objTranslationItem.pendingDays}}</td>
								<td style="color: forestgreen;"
									ng-if="objTranslationItem.pendingDays.toString().length==1  && objTranslationItem.pendingDaysFlag=='Y'">0{{objTranslationItem.pendingDays}}</td>

								<!-- <td style="color: forestgreen;"
									"
									data-ng-bind="objTranslationItem.pendingDays"></td> -->


								<td data-ng-bind="objTranslationItem.cnType"></td>
								<td data-ng-bind="objTranslationItem.query"></td>

								<td data-ng-bind="objTranslationItem.remarks"></td>


								<td class="td-actions text-center">

									<div class="buttons">
										<!-- button to show form -->
										<i class="fa  fa-pencil text-success text"
											data-ng-click="editRow(objTranslationItem.disputeId,$index)"></i>
									</div>
								</td>

										<!-- buttons to submit / cancel form -->
							</tr>
						</tbody>
					</table>
				</div>
				<footer class="panel-footer panel-footer-list">
					 <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
			<!-- /panel-body -->
		</div>
	</div>
</div>
<script type="text/ng-template" id="fileModal">

 </script>