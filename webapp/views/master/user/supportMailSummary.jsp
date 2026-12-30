<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<div class="panel-body">
					<form class="form-horizontal" name="supportMailForm" novalidate
						method="post">
						<div class="row">
							<div class="col-sm-12">
								<fieldset>

									<div class="col-md-5">
										<div class="form-group">
											<label for="inputPassword" class="control-label col-md-5">From
												Date </label>
											<div class="col-md-6">
													<ng-bs3-datepicker data-ng-model="supportMailSummary.fromDate"
													name="fromDate" id="fromDate"  placeholder="dd/mm/yyyy"
													form-name="supportMailSummaryForm" friendly-name="From Date"
													form-name="supportMailSummaryForm" />

											</div>
										</div>





									</div>
									<div class="col-md-5">


										<div class="form-group">
											<label for="inputPassword" class="control-label col-md-5">To
												Date <span style="color: red;">*</span>
											</label>
											<div class="col-md-6">

												<ng-bs3-datepicker data-ng-model="supportMailSummary.toDate"
													name="toDate" id="toDate"  placeholder="dd/mm/yyyy"
													form-name="supportMailSummaryForm" friendly-name="To Date"
													form-name="supportMailSummaryForm" />
											</div>
										</div>

									</div>

									<br>


								</fieldset>
								</fieldset>
							</div>
						</div>
						<div class="row">
							<div class="col-sm-12"></div>

							<br>
							<div class="form-actions">
								<div class="row">


									<div class="col-md-12">

										<button id="exportXl" class="btn btn-success"
											data-ng-click="submit(supportMailSummaryForm,supportMailSummary)" type="button">
											<i class="fa fa-print"></i> Excel Export
										</button>
										<button class="btn btn-info" type="reset"
										class="btn btn-success" ng-click="cancel()">
										<i class="fa fa-undo"></i> Reset
									</button>
									
																	</div>


								</div>
							</div>
							<br>
					</form>
				</div>
			</div>
		</div>



		<%-- <div class="panel-body " st-table="displayedCollection"
			st-safe-src="rowCollection">
			<div class="widget-body no-padding ">
				<div class="table-responsive ">
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
							<th class="width_12">Mail Date</th>
							<th class="width_15">Subject</th>
							<th class="width_15">Sender</th>
								<th class="width_8">Issue Type</th>
								<th class="width_8">Assigned To</th>
								<th class="width_8">Status</th>
								<th class="width_5">Action</th>
							</tr>
						</thead>
						<tbody data-ng-repeat="collection in displayedCollection ">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
							    <td data-ng-bind="collection.mailDate"></td> 	
							    <td data-ng-bind="collection.subject"></td>	
							    <td data-ng-bind="collection.sender"></td>						
							    <td data-ng-bind="collection.issueType"></td>
							    <td data-ng-bind="collection.assigendTo"></td>
								<td data-ng-bind="collection.status"></td>
							    
								<td class="td-actions text-center"><security:authorize
										access="hasRole('${form_code}_${modify}')">
										<span> <i class="fa  fa-pencil text-success text"
											data-ng-click="editRow(collection)"></i>
										</span>

							</tr>
						</tbody>
					</table>
				</div>
				<footer class="panel-footer">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
		</div> --%>