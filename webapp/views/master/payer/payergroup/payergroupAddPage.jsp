<style>
#checkboxLabel {
	display: inline-block;
}

#radioButton {
	background-color: #f5f5f5;
}

#checkboxDiv {
	min-height: 200px !important;
	overflow-y: scroll;
	overflow-x: hidden;
	max-height: 300px;
}

.newspaper {
	-webkit-column-count: 3; /* Chrome, Safari, Opera */
	-moz-column-count: 3; /* Firefox */
	column-count: 3;
	margin-left: 100px !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-0">
				<li><a>Master</a></li>
				<li><a x-ui-sref="app.master.customer">General</a></li>
				<li><a x-ui-sref="app.master.customer.customergroup">Payer
						Group</a></li>
				<li><a>Add</a></li>
			</ol>
		</div>
		<div class="panel-body" ng-init="init()">
			<form class="form-horizontal" name="CustomerGroupForm" novalidate
				method="post">
				<div class="row">
					<div st-table="displayedCollection" st-safe-src="rowcollection">
					<div class="col-sm-12">
						<div class="col-sm-12 col-md-6 col-lg-6">
								<div class="form-group">
									<label class="col-md-5 control-label"> Group Name <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-5"> 
										<input type="text" class="form-control input-sm"
											id="groupname" name="groupname"
											ng-model="CustomerGroupData.customergroupname"
											maxlength="100" validation="required"
											friendly-name="Group Name"
											typeahead="ac.customergroupname as ac.customergroupname for ac in customerGroupList| filter:$viewValue |limitTo:10 | concatCusGroupName: $viewValue"
											typeahead-min-length='1'
											typeahead-input-formatter="fetchSelectedCustomerGroupName($model,CustomerGroupData)" />
									</div>
								</div>
								</div>
								<div class="col-sm-12 col-md-6 col-lg-6">
									<div class="form-group">
									<label class="col-md-5 control-label"> Payer Country <span
										style="color: red;">*</span>
									</label>
									  <div class="col-md-5">
					             <selectivity list="countryList" id="countryName" name="countryName" data-ng-model="CustomerGroupData.countryName"
					             property="CustomerGroupData.countryName" object="countryName" validation="required" friendly-name="Country Name" form-name="CustomerGroupForm" maxlength="50"></selectivity> 
					        </div>
								</div>
						</div>
						</div>
						<label class="col-md-6 control-label"> PAYER LIST: <span
									style="color: red;"></span>
								</label>
						<div class="col-md-12 ">
							<div class="col-md-4 "></div>
							<div class="col-md-4 "></div>
							<div class="col-md-4 ">
								<input type="text" st-search=""
									class="form-control  input-sm p-tb-10 bg-white rounded padder"
									placeholder="Search" style="width: 226px; float: right;">
							</div>
						</div>
						<br>
						<div class="col-sm-1"></div>
						<div class="col-sm-12 " id="checkboxDiv">
							<div class="form-group">
								<div class="form-group">
									<div class="newspaper">
										<!-- <label for="group" id="checkboxLabel" class="col-md-12" ></label> -->
										<div
											ng-repeat="(trIndex,objPaymentOrderItem) in displayedCollection">
											<label class="checkbox-inline col-md-12" for="group{{trIndex}}"> <input
												type="checkbox" ng-model="objPaymentOrderItem.select"
												id="select{{trIndex}}"><i></i> {{objPaymentOrderItem.customername}}
											</label>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
				<br>
				<div class="form-actions">
					<br> <br>
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button"
								ng-if="!CustomerGroupData.isEdit"
								ng-click="save(CustomerGroupForm,CustomerGroupData)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success" type="button"
								ng-if="CustomerGroupData.isEdit"
								ng-click="update(CustomerGroupForm,CustomerGroupData)">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-danger" type="reset" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>