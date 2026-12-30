<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a x-ui-sref="app.finance">Operation</a></li>
				<li><a>Loading</a></li>
				<li><a>Loading vs Booking</a></li>
			</ol>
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
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel body">
			<form class="form-horizontal" name="flsSlotVarianceListForm"
				role="form" novalidate>
				<div class="row book-widget-row">
					<br />

					<div class="col-sm-12 col-md-5 ol-lg-4">
						<fieldset>

							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">Vessel</label>
								<div class="col-md-6">
									<selectivity list="vesselist" property="vessel" name="vessel"
										object="flsSlotVarianceList.vessel"></selectivity>
								</div>
							</div>

							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">Voyage</label>
								<div class="col-md-6">
									<div id="voyage_select"
										class="selectivity-input example-input selectivity-slot voyage_sel">
										<selectivity list="voyageList"
											property="flsSlotVarianceList.voyage" name="voyage"
											object="voyage"></selectivity>
									</div>
								</div>
							</div>
 							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">POL</label>
								<div class="col-md-6">
									<div id="slot_select"
										class="selectivity-input example-input selectivity-slot slot_sel">
										<select ng-model="flsSlotVarianceList.pol" multiple="multiple"
              							id="pol"  name="pol" ng-options="option.id as option.id for option in voyagePolList"
              						></select>
									</div>
								</div>
							</div>
 							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">POD</label>
								<div class="col-md-6">
									<div id="slot_select"
										class="selectivity-input example-input selectivity-slot slot_sel">
										<select ng-model="flsSlotVarianceList.pod" multiple="multiple"
              							id="pod" name="pod" ng-options="option.id as option.id for option in voyagePodList"
              						></select>
									</div>
								</div>
							</div>


							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">Slot
									A/C</label>
								<div class="col-md-6">
									<div id="slot_select"
										class="selectivity-input example-input selectivity-slot slot_sel">
										<selectivity list="slotList"
											property="flsSlotVarianceList.slot" name="slot"></selectivity>
									</div>
								</div>
							</div>



							<div class="form-group form-group-label-left">

								<label class="col-md-4 col-md-offset-1 control-label ">Customer</label>
								<div class="col-md-6">
									<selectivity list="mloList"
										property="flsSlotVarianceList.mlo" name="mlo"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>


					<div class="col-sm-12 col-md-5 ol-lg-4">
						<fieldset>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">Service</label>
								<input type="text" data-ng-model="service" disabled="disabled"
									class="col-md-6 control-label text-left " />
							</div>
							<div class="form-group form-group-label-left">
								<label class="col-md-4 col-md-offset-1 control-label ">Activity</label>
								<input type="text" data-ng-model="activity" disabled="disabled"
									class="col-md-6 control-label text-left " />
							</div>
						</fieldset>
					</div>

				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<security:authorize access="hasRole('${form_code}_${view}')">
								<button class="btn btn-success" type="button"
									data-ng-click="flsSlotVariance(flsSlotVarianceList,'FinalView')">
									<i class="fa "></i>View
								</button>

<!-- 								<button class="btn btn-primary" type="button" id="refreshVariance" -->
<!-- 									data-ng-click="refreshVariance()"> -->

<!-- 									<i class="fa "></i>Refresh Variance -->
<!-- 								</button> -->

							</security:authorize>
							<button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
						</div>
					</div>
				</div>
			</form>

		</div>
	</div>
</div>
<script type="text/ng-template" id="myModalContentl">
<div class="modal-header"></div>
<div class="row">
<div class="col-lg-12">
		<div class="form-group">
<label class="control-label padder-v padder fontSize16">{{errorName}}</label>
		</div>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-warning" ng-click="closeErrorDialog()">Close</button>
</div>
</div>
</div>
</script>