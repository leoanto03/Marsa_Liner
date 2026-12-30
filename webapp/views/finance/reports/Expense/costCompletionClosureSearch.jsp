<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.loading-dots-spinner {
	display: flex;
	justify-content: center;
	align-items: center;
	gap: 10px;
	margin: 20px auto;
}

.loading-dots-spinner .dot {
	width: 15px;
	height: 15px;
	background-color: #3498db;
	border-radius: 50%;
	animation: pulse 1.5s infinite;
}

.loading-dots-spinner .dot:nth-child(2) {
	animation-delay: 0.2s;
}

.loading-dots-spinner .dot:nth-child(3) {
	animation-delay: 0.4s;
}

@
keyframes pulse { 0%, 100% {
	transform: scale(1);
	opacity: 1;
}

50


%
{
transform


:


scale
(


1
.5


)
;


opacity


:


0
.5
;


}
}
.cg-busy-default-text {
	text-align: center;
	font-size: 16px;
	color: #555;
	margin-top: 10px;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body" style="font-weight: 600;">
			<form class="form-horizontal" name="costCompletionClosureForm">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12"
						style="display: block; padding-right: 10%;">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="control-label col-md-5">Year</label>
									<div class="col-md-6">
										<selectivity list="yearList" property="costCompletion.year"
											ng-model="costCompletion.year" name="month"
											validation="required" friendly-name="Month"
											form-name="costCompletionClosureForm"></selectivity>
									</div>
								</div>

								<div class="form-group">
									<label class="control-label col-md-5"> Month</label>
									<div class="col-md-6">
										<selectivity list="monthList" property="costCompletion.month"
											ng-model="costCompletion.month" name="month"
											validation="required" friendly-name="Month"
											form-name="costCompletionClosureForm"></selectivity>
									</div>
								</div>

								<div class="form-group">
									<label class="control-label col-md-5"> Sailing Date </label>
									<div class="col-md-6 inputGroupContainer">
										<div class="input-group input-append date" id="saildate">

											<input type="text" class="form-control input-sm   text-left"
												name="saildate" id="saildate"
												ng-model="costCompletion.saildate" placeholder='dd/mm/yyyy' />
											<span class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
							</fieldset>
						</div>
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label"> Vessel </label>
									<div class="col-md-6">
										<selectivity list="vesselList"
											property="costCompletion.vesselCode" id="vesselCode"
											name="vesselCode" ng-model="costCompletion.vesselCode"
											friendly-name="vesselCode"
											form-name="costCompletionClosureForm"></selectivity>
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-5 control-label"> Voyage </label>
									<div class="col-md-6">
										<selectivity list="voyageList"
											property="costCompletion.voyageCode" id="voyageCode"
											name="voyageCode" ng-model="costCompletion.voyageCode"
											friendly-name="voyageCode"
											form-name="costCompletionClosureForm"></selectivity>
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-5 control-label"> </label>
									<div class="col-md-6">
										<div class="input-group" id="active">
											<label class="i-checks m-b-none"> <input
												type="checkbox" ng-model="costCompletion.includeHideVoy">
												<i></i>
											</label> <label class="control-label">Include Hidden Voyages </label>
										</div>
									</div>
								</div>
							</fieldset>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>

								<div class="form-group">
									<label class="col-md-5 control-label"> Port </label>
									<div class="col-md-6">
										<selectivity list="polList" property="costCompletion.port"
											id="port" ng-model="costCompletion.port" name="port"
											friendly-name="port" form-name="costCompletionClosureForm"></selectivity>
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-5 control-label">Account Head</label>
									<div class="col-md-6">
										<select id="ah_id" multiple="multiple" name="accountHead"
											ng-model="costCompletion.accountHeadl"
											ng-options="option.text for option in accountHeadList"
											data-dropdownmultiselect>
											<option data-ng-repeat="option in accountHeadList"
												value="{{getpolId(option)}}"
												data-ng-bind-template="{{option.accountHead}}"></option>
										</select>
										<!-- <selectivity list="accountHeadList"
											property="costCompletion.accountHead" id="accountHead"></selectivity> -->
									</div>
								</div>
								
								
									<div class="form-group">
										<label class="col-md-5 control-label"> Company <span style="color: red;">*</span>
										</label>
										<div class="col-md-6">												
												<select id="txtCompanyCode" multiple="multiple"
												name="multiselect[]" ng-model="costCompletion.company"
												ng-options="option.id as option.text for option in companyList"
												data-dropdownmultiselect>
												<option data-ng-repeat="option in companyList"
													value="{{getOptionId(option)}}"
													ng-selected="isOptionSelected(option)"
													data-ng-bind-template="{{option.text}}"></option>
											</select>
										</div>
									</div>
							</fieldset>
						</div>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-primary"
									ng-click="search(costCompletion)"
									style="background-color: forestgreen !important;">
									<i class="fa fa-search"></i>Search
								</button>
							</security:authorize>
							<button class="btn btn-info" type="reset" class="btn btn-success"
								ng-click="formreset()">
								<i class="fa fa-undo"> </i>Reset
							</button>
						</div>
					</div>
				</div>
				<br>
				<div class="panel panel-default panel-default-list"
					st-table="displayedCollection" st-safe-src="rowCollection">
					<%@include file="/views/layout/panel-header.jsp"%>
					<div class="panel-body padding-0">
						<div class="table-responsive ">
							<table
								class="table table-striped table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
									<th class="text-center sorting" st-sort="company">Company</th>
										<th class="text-center sorting" st-sort="year">Year</th>
										<th class="text-center sorting" st-sort="week">Month</th>
										<th class="text-center sorting" st-sort="vesselId">VESSEL</th>
										<th class="text-center sorting" st-sort="voyageId">VOYAGE</th>
										<th class="text-center sorting" st-sort="rotation">Port
											Rotation</th>
										<th class="text-center sorting" st-sort="provision">Pending
											Provisions</th>
										<!-- <th class="sorting" st-sort="pod">POD</th>
								<th class="sorting" st-sort="fpod">FPOD</th>
								<th class="sorting" st-sort="mloname">CUST</th>
								<th class="sorting" st-sort="totalteus">Total Teus</th> -->
										<th class="text-center">ACTION</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body"
									style="font-weight: normal; text-align: center;">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="objItem in displayedCollection">

										<td>{{objItem.company}}</td>
										<td>{{objItem.year}}</td>
										<td>{{objItem.month}}</td>
										<td>{{objItem.vesselId}}</td>
										<td>{{objItem.voyageId}}</td>
										<td>{{objItem.rotation}}</td>
										<td>{{objItem.provision}}</td>
										<!-- <td>{{objItem.pod}}</td>
								<td>{{objItem.fpod}}</td>
								<td>{{objItem.mloname}}</td>
								<td>{{objItem.totalteus}}</td> -->
										<td class="td-actions text-center"><security:authorize
												access="hasRole('${form_code}_${add}')">
												<span> <i class="fa fa-search" data-toggle="tooltip"
													data-ng-click="viewProvision(objItem)"
													data-original-title="View Provision" tooltip></i>
												</span>
											</security:authorize> <security:authorize
												access="hasRole('${form_code}_${approve}')">
												<span ng-if="objItem.hidevoy=='N'"> <i class="fa fa-toggle-off"
													data-ng-click="hideVoyage(objItem,'Hide')" data-toggle="tooltip"
													data-original-title="Hide Voyage" tooltip
													style="color: salmon; font-size: larger; font-weight: bolder; padding-left: 2%;"></i>
												</span>
											</security:authorize> <security:authorize
												access="hasRole('${form_code}_${unlock}')">
												<span ng-if="objItem.hidevoy=='Y'"> <i class="fa fa-toggle-on"
													data-ng-click="hideVoyage(objItem,'unHide')" data-toggle="tooltip"
													data-original-title="Unlock Voyage" tooltip
													style="color: salmon; font-size: larger; font-weight: bolder; padding-left: 2%;"></i>
												</span>
											</security:authorize></td>
									</tr>
									<tr x-ng-show="showEmptyLabel">
										<td colspan="6" class="text-center">No Records Found</td>
									</tr>
								</tbody>
							</table>
						</div>


						<footer class="panel-footer">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>
				</div>

			</form>
		</div>
	</div>
</div>
<div  class="LoadingIndicator" style="display:none;">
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
  </div><div class="cg-busy-default-text ng-binding">Loading...</div></div></div>
  </div>