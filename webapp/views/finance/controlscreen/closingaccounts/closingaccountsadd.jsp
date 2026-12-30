<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">


	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="accountClosingForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12"></div>
				</div>
				<div class="row book-widget-row"></div>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-6 col-lg-6">
						<div class="form-group">
							<label class="col-md-5 control-label">From Date</label>
							<div class="col-md-7 ">
								<div class="input-group input-append date" id="issueDate">
									<input type="text" class="form-control input-sm"
										name="issueDate" placeholder="dd/mm/yyyy" id="txtIssueDate"
										ng-model="closeact.fromDate" /> <span
										class="input-group-addon add-on"> <span
										class="glyphicon glyphicon-calendar"></span>
									</span>
								</div>

							</div>
						</div>
						<div class="form-group">
							<label class="col-md-5 control-label"> Company </label>
							<div class="col-md-7">
								<select class="form-control input-sm" id="companyCode"
									name="companyCode" ng-model="closeact.company"
									ng-options="option.text for option in companyList">
								</select>

								<!-- <select id="pol" multiple="multiple" name="pol"
										ng-model="loadingAvgReport.lpol"
										ng-options="option.id for option in polList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in polList"
											value="{{getpolId(option)}}"
											data-ng-bind-template="{{option.pol}}"></option>
									</select> -->

							</div>
						</div>
					</div>

					<div class="col-sm-12 col-md-12 col-lg-6">
						<div class="form-group">
							<label class="col-md-5 control-label">To Date</label>
							<div class="col-md-7 ">
								<div class="input-group input-append date" id="issueDate1">
									<input type="text" class="form-control " name="issueDate1"
										id="txtIssueDate1" data-ng-model="closeact.toDate"
										placeholder='dd/mm/yyyy' /> <span
										class="input-group-addon add-on"> <span
										class="glyphicon glyphicon-calendar"></span>
									</span>
								</div>
							</div>
						</div>
					<!-- 	<div class="form-group">
							<label class="col-md-5 control-label">Group Head Code</label>
							<div class="col-md-7">
								<div class="radio radio-inline" ng-repeat="obj in groupHeadList">
									<label class="i-checks"> <input type="radio"
										class="radiobox style-0" ng_model="closeact.groupHeadCode"
										value="{{obj.id}}" name=groupHeadCode checked="checked">
										<i></i> {{obj.text}}
									</label>
								</div>
							</div>
						</div> -->
					</div>
				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button"
											ng-click="submit(closeact)">
											<i class="fa fa-save"></i> Submit
										</button>
										<button class="btn btn-danger" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i> Cancel
										</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<div class="row" ng-if="rowCollection.length>0">
					<div class="col-md-12">
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr><!-- <th class="sorting width_10" >Sub Group Code</th> -->
										<th class="sorting width_10">Acct. Code</th>
										<th class="sorting width_10" >Acct. Name</th>
										<th class="sorting width_10" >Debit</th>
										<th class="sorting width_10" >Credit</th>
										<th class="sorting width_10" >Balance</th>
										<th class="sorting width_10" >Local Debit</th>
										<th class="sorting width_10" >Local Credit</th>
										<th class="sorting width_10" >Local Balance</th>
									</tr>
								</thead>

								<tbody>
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="objItem in rowCollection">
										<!-- <td class="sorting width_15" ng-bind="objItem.subgroupcode"></td> -->
										<td class="sorting width_20" ng-bind="objItem.accCode"></td>
										<td class="sorting width_20" ng-bind="objItem.accName"></td>
										<td class="sorting width_20" ng-bind="objItem.debit"></td>
										<td class="sorting width_20" ng-bind="objItem.credit"></td>
										<td class="sorting width_20" ng-bind="objItem.balance"></td>
										<td class="sorting width_20" ng-bind="objItem.localdebit"></td>
										<td class="sorting width_20" ng-bind="objItem.localcredit"></td>
										<td class="sorting width_20" ng-bind="objItem.localbalance"></td>
 
								</tbody>
							</table>
							
						</div>
						
					</div>
				</div>
				
					<div class="row" ng-if="rowCollection.length>0">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button"
											ng-click="saveData(rowCollection)">
											<i class="fa fa-save"></i> Close
										</button>
										<button class="btn btn-danger" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i> Cancel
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
</div>
