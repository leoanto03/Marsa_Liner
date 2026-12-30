<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<!-- <div class="panel-heading panel-heading-form font-bold"> -->
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="accountingyearcloseForm"
				ng-submit="save(accountingyearcloseForm)" novalidate>



				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
						<fieldset>


							<div class="form-group">
								<label class="col-md-4 control-label"> Insurer <span
									class="red">*</span>
								</label>
								<div class="col-md-5 inputGroupContainer">
									<div class="input-group">
										<input type="text" class="form-control input-sm"
											id="insurerCode" name="insurerCode"
											ng-model="insurer.insurerCode" validation="required"
											friendly-name="Insurer"
											typeahead="ac.id as ac.text for ac in charterNameList| filter:$viewValue |limitTo:10"
											typeahead-min-length='1'
											typeahead-input-formatter="fetchSelectedCharterhireName($model,charterHireHDRBean)" />

										<span class="input-group-addon add-on input-sm"
											ng-click="addInsurerOrBroker(insurer.insurerCode,insurer.insurerType)">
											<span class="fa fa-plus"></span>
										</span>
									</div>

								</div>
							</div>
<br> 
							<!-- <div class="form-group">
									<label class="col-md-4 control-label"> Insurer Name
									</label>
									<div class="col-md-5">
									<textarea ng-model="insurer.insurerName" name="insurerName" class="custom-scroll width_100" rows="2" 
									validator="required" valid-method="submit" message-id="insurerName" id="insurerName" disabled></textarea>
										
									</div>
								</div> -->


							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer"
								style="border: 0px solid Red">
								<thead class="dataTables-Main-Head">
									<tr>
										<th>Insurer Code</th>
										<th>Insurer Name</th>
									</tr>
								</thead>
								<tbody>
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="objItem in insurerDtlList">
										<td class=" width_50">{{objItem.insurerCode}}</td>
										<td class=" width_50">{{objItem.insurerName}}</td>
									</tr>
									<tr x-ng-show="showEmptyLabel">
										<td colspan="6">No Records Found</td>
									</tr>
								</tbody>
							</table>
							<br><br><br><br>
						</fieldset>
					</div>
					
				</div>
<br> 
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label"> Broker <span
									class="red">*</span>
								</label>
								<div class="col-md-5 inputGroupContainer">
									<div class="input-group">
										<input type="text" class="form-control input-sm" id="broker"
											name="broker" ng-model="insurer.broker" validation="required"
											friendly-name="broker"
											typeahead="ac.id as ac.text for ac in charterNameList| filter:$viewValue |limitTo:10"
											typeahead-min-length='1'
											typeahead-input-formatter="fetchSelectedCharterhireName($model,charterHireHDRBean)" />

										<span class="input-group-addon add-on input-sm"
											ng-click="addInsurerOrBroker(insurer.broker,insurer.brokerType)">
											<span class="fa fa-plus"></span>
										</span>
									</div>

								</div>
							</div>
<br> 
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer"
								style="border: 0px solid Red">
								<thead class="dataTables-Main-Head">
									<tr>
										<th>Broker Code</th>
										<th>Broker Name</th>
									</tr>
								</thead>
								<tbody>
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="objItem in brokerDtlList">
										<td class=" width_50">{{objItem.brokerCode}}</td>
										<td class=" width_50">{{objItem.brokerName}}</td>
									</tr>
									<tr x-ng-show="showEmptyLabel">
										<td colspan="6">No Records Found</td>
									</tr>
								</tbody>
							</table>
<br><br>   
						</fieldset>
					</div>
				</div>


				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<security:authorize access="hasRole('${form_code}_${add}')">
								<button class="btn btn-success" type="submit">
									<i class="fa fa-save"></i> Save
								</button>
							</security:authorize>

							<button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-danger" ng-click="cancel()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
