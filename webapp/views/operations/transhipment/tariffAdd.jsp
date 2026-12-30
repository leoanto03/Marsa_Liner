<style>
.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
</style>

<div class="panel panel-default panel-default-form">

	<div class="panel-heading panel-heading-form font-bold">
		<ol class="breadcrumb padding-left-0">
			<li><a> Sales </a></li>
			<li><a>Pricing</a></li>
			<li><a>Tariffs Add</a></li>

		</ol>
	</div>
	<div class="panel-body">
		<section widget-grid id="widget-grid">
			<div class="row">
				<article class="col-sm-12">
					<div class="panel-body">
						<form name="tariffsAddForm" class="form-horizontal"  role="form" >							
							<div class="row book-widget-row">
                               <div class="col-sm-10 col-md-6 col-lg-6">
									<fieldset>
										<div class="form-group" ng-if="isEdit" >
											<label class="col-md-4 control-label">Tariff ID<span
												style="color: red;"></span></label>
											<div class="col-md-5">
												<label class="col-md-6 control-label"
													>{{tariffData.costId}}</label>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label">POL<span
												style="color: red;">*</span></label>
											<div class="col-md-5">
												<selectivity list="polList" property="tariffData.pol"
													id="pol"></selectivity>
											</div>
										</div>
										<!-- </fieldset>
										</div> -->
								
										<!-- <div class="col-sm-12 col-md-6 col-lg-6">
									<fieldset> -->
										<div class="form-group">
											<label class="col-md-4 control-label"> M20 <span
												style="color: red;">*</span>
											</label> <label class="col-md-1 control-label"> </label>
											<div class="col-md-5">
												<input type="number"
													class="text-right form-control input-sm" name="m20"
													validation="required/numeric" friendly-name="m20" id="m20"
													ng-model="tariffData.m20"  form-name="tariffsAddForm"
													ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0"
													required>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label"> M40 <span
												style="color: red;">*</span>
											</label> <label class="col-md-1 control-label"> </label>
											<div class="col-md-5">
												<input type="number"
													class="text-right form-control input-sm" name="m40"
													validation="required/numeric" friendly-name="m40" id="m40"
													ng-model="tariffData.m40"  form-name="tariffsAddForm"
													ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0"
													required>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label"> M45 <span
												style="color: red;">*</span>
											</label> <label class="col-md-1 control-label"> </label>
											<div class="col-md-5">
												<input type="number"
													class="text-right form-control input-sm" name="m45"
													validation="required/numeric" friendly-name="m45" id="m45"
													ng-model="tariffData.m45" form-name="tariffsAddForm"
													ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0"
													required>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label"> D20 <span
												style="color: red;">*</span>
											</label> <label class="col-md-1 control-label"> </label>
											<div class="col-md-5">
												<input type="number"
													class="text-right form-control input-sm" name="d20"
													validation="required/numeric" friendly-name="d20" id="d20"
													ng-model="tariffData.d20"  form-name="tariffsAddForm"
													ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0"
													required>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label"> D40 <span
												style="color: red;">*</span>
											</label> <label class="col-md-1 control-label"> </label>
											<div class="col-md-5">
												<input type="number"
													class="text-right form-control input-sm" name=" d40 "
													validation="required/numeric" friendly-name=" d40 "
													id=" d40 " ng-model="tariffData. d40 "  form-name="tariffsAddForm"
													ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0"
													required>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label"> D45 <span
												style="color: red;">*</span>
											</label> <label class="col-md-1 control-label"> </label>
											<div class="col-md-5">
												<input type="number"
													class="text-right form-control input-sm" name="d45"
													validation="required/numeric" friendly-name="d45" id="d45"
													ng-model="tariffData.d45"  form-name="tariffsAddForm"
													ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0"
													required>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label"> R20 <span
												style="color: red;">*</span>
											</label> <label class="col-md-1 control-label"> </label>
											<div class="col-md-5">
												<input type="number"
													class="text-right form-control input-sm" name="r20"
													validation="required/numeric" friendly-name="r20" id="r20"
													ng-model="tariffData.r20"  form-name="tariffsAddForm"
													ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0"
													required>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label"> R40 <span
												style="color: red;">*</span>
											</label> <label class="col-md-1 control-label"> </label>
											<div class="col-md-5">
												<input type="number"
													class="text-right form-control input-sm" name="r40"
													validation="required/numeric" friendly-name="r40" id="r40"
													ng-model="tariffData.r40"  form-name="tariffsAddForm"
													ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0"
													required>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label"> Oogr20 <span
												style="color: red;">*</span>
											</label> <label class="col-md-1 control-label"> </label>
											<div class="col-md-5">
												<input type="number"
													class="text-right form-control input-sm" name="oogr20"
													validation="required/numeric" friendly-name="oogr20"
													id="oogr20" ng-model="tariffData.oogr20"  form-name="tariffsAddForm"
													ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0"
													required>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label"> Oogr40 <span
												style="color: red;">*</span>
											</label> <label class="col-md-1 control-label"> </label>
											<div class="col-md-5">
												<input type="number"
													class="text-right form-control input-sm" name="oogr40"
													validation="required/numeric" friendly-name="oogr40"
													id="oogr40" ng-model="tariffData.oogr40"  form-name="tariffsAddForm"
													ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0"
													required>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label"> Imco20 <span
												style="color: red;">*</span>
											</label> <label class="col-md-1 control-label"> </label>
											<div class="col-md-5">
												<input type="number"
													class="text-right form-control input-sm" name="imco20"
													validation="required/numeric" friendly-name="imco20"
													id="imco20" ng-model="tariffData.imco20"  form-name="tariffsAddForm"
													ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0"
													required>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label"> Imco40 <span
												style="color: red;">*</span>
											</label> <label class="col-md-1 control-label"> </label>
											<div class="col-md-5">
												<input type="number"
													class="text-right form-control input-sm" name="imco40"
													validation="required/numeric" friendly-name="imco40"
													id="imco40" ng-model="tariffData.imco40"  form-name="tariffsAddForm"
													ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0"
													required>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label"> Flexi20 <span
												style="color: red;">*</span>
											</label> <label class="col-md-1 control-label"> </label>
											<div class="col-md-5">
												<input type="number"
													class="text-right form-control input-sm" name="flexi20"
													validation="required/numeric" friendly-name="flexi20"
													id="flexi20" ng-model="tariffData.flexi20"  form-name="tariffsAddForm"
													ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0"
													required>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label"> Flexi40 <span
												style="color: red;">*</span>
											</label> <label class="col-md-1 control-label"> </label>
											<div class="col-md-5">
												<input type="number"
													class="text-right form-control input-sm" name="flexi40"
													validation="required/numeric" friendly-name="flexi40"
													id="flexi40" ng-model="tariffData.flexi40"  form-name="tariffsAddForm"
													ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0"
													required>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label"> Di20 <span
												style="color: red;">*</span>
											</label> <label class="col-md-1 control-label"> </label>
											<div class="col-md-5">
												<input type="number"
													class="text-right form-control input-sm" name="di20"
													validation="required/numeric" friendly-name="di20"
													id="di20" ng-model="tariffData.di20"  form-name="tariffsAddForm"
													ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0"
													required>
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label"> Di40 <span
												style="color: red;">*</span>
											</label> <label class="col-md-1 control-label"> </label>
											<div class="col-md-5">
												<input type="number"
													class="text-right form-control input-sm" name="di40"
													validation="required/numeric" friendly-name="di40"
													id="di40" ng-model="tariffData.di40"  form-name="tariffsAddForm"
													ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0"
													required>
											</div>
										</div>
									</fieldset>
								</div>
								<div class="col-sm-10 col-md-6 col-lg-6">
									<fieldset>
										<div class="form-group">										
											<label class="col-md-4 control-label">POD<span
												style="color: red;">*</span></label>
											<div class="col-md-6">
												<selectivity list="podList" property="tariffData.pod"
													id="pod"></selectivity>
											</div>
										</div>
										<div class="form-group">
								<label class="col-md-4 control-label"> Line Type <span
									style="color: red;"></span>
								</label>
								<div class="col-md-4">
									<input type="text" class="form-control input-sm"
										name="lType" ng-model="tariffData.lType" id="lType"
										validation="required" friendly-name="LineType"
										form-name="tariffsAddForm">
								</div>
							</div>
								<div class="form-group">
								<label class="col-md-4 control-label"> Stack <span
									style="color: red;"></span>
								</label>
								<div class="col-md-4">
									<input type="text" class="form-control input-sm"
										name="stack" ng-model="tariffData.stack" id="stack"
										validation="required" friendly-name="stack"
										form-name="tariffsAddForm">
								</div>
							</div>	<div class="form-group">
								<label class="col-md-4 control-label"> Shipment <span
									style="color: red;"></span>
								</label>
								<div class="col-md-4">
									<input type="text" class="form-control input-sm"
										name="shipment" ng-model="tariffData.shipment" id="shipment"
										validation="required" friendly-name="shipment"
										form-name="tariffsAddForm">
								</div>
							</div>	<div class="form-group">
								<label class="col-md-4 control-label"> container Type <span
									style="color: red;"></span>
								</label>
								<div class="col-md-4">
									<input type="text" class="form-control input-sm"
										name="cType" ng-model="tariffData.cType" id="cType"
										validation="required" friendly-name="ContainerType"
										form-name="tariffsAddForm">
								</div>
							</div>
							
										</fieldset>
										</div>
							</div>
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" ng-if="!isEdit"
											type="button" ng-click="save(tariffsAddForm,tariffData)">
											<i class="fa fa-save"></i> Save
										</button>
										<button class="btn btn-success" ng-if="isEdit"
											type=" button" ng-click="update(tariffsAddForm,tariffData)">
											<i class="fa fa-save"></i> Update
										</button>
										<button class="btn btn-danger" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i> Cancel
										</button>
									</div>
								</div>
							</div>
						</form>
					</div>
				</article>
			</div>
		</section>
	</div>
</div>
<!-- <div class="row">
	<div class="col-sm-12 col-md-12 col-lg-12">
		<span class="padding-left-10"> <a
			class="btn btn-primary btn-sm" data-ng-click="algorithmView()">
				Algorithm </a>
		</span>
	</div>
</div>


<script type="text/ng-template" id="algorithmModal">
<div class="modal-header"> Rate Control Algorithm </div>
<div class="row">
<div class="width_90 m-n-auto">
	<iframe title='Rate Control Algorithm' class='' 
        width='625' height='500' src='assets/algorithm_Docs/Rate_Control_Algorithm.pdf'
         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script>
 -->