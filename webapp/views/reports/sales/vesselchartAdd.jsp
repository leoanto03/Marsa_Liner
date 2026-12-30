<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="PortIsoCreationForm" role="form"
				novalidate method="post">

				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label"> Vessel Code<span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<selectivity list="vesselList" property="vesselchar.vesselCode"
										id="vessel_Code" 
										name="vesselCode" object="vesselObj"></selectivity>
								</div>
							</div>
							<div class="form-group">

								<label class="col-md-4 control-label">Charter From Date<span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<ng-bs3-datepicker data-ng-model="vesselchar.charterfromdate"
										 id="charter_fromdate"
										 name="charterfromdate" 
										date-format="DD/MM/YYYY HH:mm:ss"   />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Charter To Date<span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<ng-bs3-datepicker data-ng-model="vesselchar.chartertodate"
										id="charterto_date" 
										 date-format="DD/MM/YYYY HH:mm:ss" />
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Charter Amount<span
									style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<input rows="2" class="form-control" name="Description"
										ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" id="charter_amount"
										 name="charteramount"
										ng-model="vesselchar.charteramount">
								</div>
							</div>
						</fieldset>
					</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" ng-if="!edit"
								class="btn btn-success" ng-click="save(vesselchar)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success" ng-if="edit"
								ng-click="update(vesselchar)">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>

			</form>
		</div>
	</div>
</div>