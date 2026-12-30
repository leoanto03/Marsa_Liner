<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="bpAddForm" class="form-horizontal" role="form">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
						<fieldset>
							<div class="form-group" ng-if="banPrefixesHideData.isEdit">
								<label class="col-md-4 control-label">BP ID<span
									style="color: red;"></span></label>
								<div class="col-md-5">
									<label class="col-md-6 control-label" >{{banPrefixes.bpId}}</label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> From Date <span
									style="color: red;">*</span>
								</label> <label class=" control-label"> </label>
								<div class="col-md-5">
									<ng-bs3-datepicker
										data-ng-model="banPrefixes.fromDate"
										date-format="DD/MM/YYYY HH:mm "
										id="fromDate" name="From Date"
										form-name="bpAddForm" friendly-name="From Date"
										validation="required" />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> To Date <span
									style="color: red;">*</span>
								</label> <label class=" control-label"> </label>
								<div class="col-md-5">
									<ng-bs3-datepicker
										data-ng-model="banPrefixes.toDate"
										date-format="DD/MM/YYYY HH:mm"
										id="toDate" name="To Date"
										form-name="bpAddForm" friendly-name="To Date"
										validation="required" />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Vessel 
								</label> <label class=" control-label"> </label>
								<div class="col-md-5">
									<selectivity list="vesselList" id="vesselCode" name="Vessel"
										property="banPrefixes.vesselCode"
										ng-model="banPrefixes.vesselCode"
										friendly-name="Vessel" form-name="bpAddForm"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<div class="col-md-4"
									style="border: 0px solid Red; text-align: right">
									<label class="control-label"> Banned Prefixes <span style="color: red;">*</span> </label>
								</div>
								<div class="col-md-6">
									<textarea class="text-left form-control input-sm" rows="3"
										ng-model="banPrefixes.prefixes" name="prefixes"
										style="resize: none" form-name="bpAddForm"></textarea>
								</div>
							</div>
							</fieldset>
						</div>
					</div>
		<div class="form-actions">
			<div class="row">
				<div class="col-md-12">
					<button class="btn btn-success"  ng-if="!isEdit"
					type="button" ng-click="save(bpAddForm,banPrefixes)" >
						<i class="fa fa-save"></i> Save
					</button>
					<button class="btn btn-success" ng-if="isEdit"
					type="button" ng-click="update(bpAddForm,banPrefixes)">
						<i class="fa fa-save"></i> Update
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

