<style>
.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
</style>
<div class="wrapper-md "> <!-- ng-init="FetchContainerList();" -->
	<div class="panel panel-default panel-default-form">
		<%-- <%@include file="/views/layout/panel-header-form.jsp"%> --%>
		<div class="panel panel-default panel-default-form ">
			<div class="panel-heading panel-heading-form font-bold">
				<ol class="breadcrumb padding-left-0">
					<li><a> Finance </a></li>
					<li><a>Control Screen</a></li>
					<li><a>Freight tax Tariff Add</a></li>

				</ol>
			</div>
			<div class="panel-body">
				<section widget-grid id="widget-grid">
					<div class="row">
						<article class="col-sm-12">
							<div class="panel-body">
								<form class="form-horizontal" name="rateControlAddForm"
									novalidate>
									<div class="row">
										<div class="col-sm-12 col-md-4 col-lg-6">
											<fieldset>
												<div class="form-group">
													<label class="col-md-4 control-label" ng-if="!rateControlValidate.isEdit">Port<span
														style="color: red;">*</span></label>
													<div class="col-md-5">
														<selectivity list="polList" property="rateControlData.pol"
															id="pol" ng-if="!rateControlValidate.isEdit"></selectivity>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label" ng-if="rateControlValidate.isEdit">Port<span
														style="color: red;">*</span></label>
													<div class="col-md-5">
													<label class="control-label" ng-if="rateControlValidate.isEdit">{{rateControlData.pol}}
												</label>
													</div>
												</div>

												<div class="form-group" ng-if="!rateControlValidate.isEdit">
									        <label class="col-md-4 control-label" >From Date<span style="color: red;">*</span></label>       
									           <div class="col-md-5">
									           <ng-bs3-datepicker ng-model="rateControlData.fromdate"
											friendly-name="{{ 'Row' + ($index+1) + '(Vaild till)'}}"
											id="fromdate{{trIndex}}" placeholder='dd/mm/yyyy'
											date-format="DD/MM/YYYY" />
									          </div>
									       </div>
									       
									       <div class="form-group" ng-if="rateControlValidate.isEdit">
									        <label class="col-md-4 control-label" >From Date<span style="color: red;">*</span></label>       
									           <div class="col-md-5">
									           <ng-bs3-datepicker ng-model="rateControlData.fromdate"
											friendly-name="{{ 'Row' + ($index+1) + '(Vaild till)'}}"
											id="fromdate{{trIndex}}" placeholder='dd/mm/yyyy'
											date-format="DD/MM/YYYY" ng-disabled="true"/>
									          </div>
									       </div>

												<div class="form-group">
													<label class="col-md-4 control-label" ng-if="!rateControlValidate.isEdit" >Currency<span
														style="color: red;">*</span></label>
													<div class="col-md-5">
														<selectivity list="currencyList"
															property="rateControlData.currency" id="currency" ng-if="!rateControlValidate.isEdit" ></selectivity>
													</div>
												</div>
												
												<div class="form-group">
													<label class="col-md-4 control-label" ng-if="rateControlValidate.isEdit">Currency<span
														style="color: red;">*</span></label>
													<div class="col-md-5">
													  <label class="control-label" ng-if="rateControlValidate.isEdit">{{rateControlData.currency}}
												</label>
													</div>
												</div>
											</fieldset>
										</div>
										<div class="col-sm-12 col-md-4 col-lg-6">
											<fieldset>

												<div class="form-group">
													<label class="col-md-4 control-label" ng-if="!rateControlValidate.isEdit">Port-POD<span
														style="color: red;">*</span></label>
													<div class="col-md-5">
														<selectivity list="polList" property="rateControlData.pod" ng-if="!rateControlValidate.isEdit"
															id="pol"></selectivity>
													</div>
												</div>
												
												<div class="form-group">
													<label class="col-md-4 control-label" ng-if="rateControlValidate.isEdit">Port-POD<span
														style="color: red;">*</span></label>
													<div class="col-md-5">
													<label class="control-label" ng-if="rateControlValidate.isEdit">{{rateControlData.pod}}
												</label>
													</div>
												</div>
												
												<div class="form-group" ng-if="!rateControlValidate.isEdit">
									        <label class="col-md-4 control-label" >To Date</label>       
									           <div class="col-md-5">
									            <ng-bs3-datepicker ng-model="rateControlData.todate"
											friendly-name="{{ 'Row' + ($index+1) + '(Vaild till)'}}"
											id="todate{{trIndex}}" placeholder='dd/mm/yyyy' 
											date-format="DD/MM/YYYY" />
									          </div>
									       </div>
									       
									       <div class="form-group" ng-if="rateControlValidate.isEdit">
									        <label class="col-md-4 control-label" >To Date</label>       
									           <div class="col-md-5">
									            <ng-bs3-datepicker ng-model="rateControlData.todate"
											friendly-name="{{ 'Row' + ($index+1) + '(Vaild till)'}}"
											id="todate{{trIndex}}" placeholder='dd/mm/yyyy'
											date-format="DD/MM/YYYY" />
									          </div>
									       </div>


												<div class="form-group">
													<label class="col-md-4 control-label" ng-if="!rateControlValidate.isEdit">Rate<span
														style="color: red;"> *</span></label>
													<div class="col-md-5">
														<input type="text" class="form-control input-sm"
															id="rate" name="rate"
															validation="required|numeric" ng-pattern-restrict="^[0-9\.]+$" friendly-name="rate"
															ng-model="rateControlData.rate" ng-if="!rateControlValidate.isEdit" />
													</div>
												</div>
												
												<div class="form-group">
													<label class="col-md-4 control-label" ng-if="rateControlValidate.isEdit">Rate<span
														style="color: red;"> *</span></label>
													<div class="col-md-5">
													<label class="control-label" ng-if="rateControlValidate.isEdit">{{rateControlData.rate}}
												</label>
													</div>
												</div>




											</fieldset>
										</div>
									</div>
									<div class="form-actions">
										<div class="row">
											<div class="col-md-12">
												<button class="btn btn-success"
													ng-if="!rateControlValidate.isEdit" type="submit"
													ng-click="save(rateControlAddForm,rateControlData,rateControlValidate)">
													<i class="fa fa-save"></i> Save
												</button>
												<button class="btn btn-success"
													ng-if="rateControlValidate.isEdit" type="submit"
													ng-click="save(rateControlAddForm,rateControlData,rateControlValidate)">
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
		<div class="row">
			<!-- <div class="col-sm-12 col-md-12 col-lg-12">
				<span class="padding-left-10"> <a
					class="btn btn-primary btn-sm" data-ng-click="algorithmView()">
						Algorithm </a>
				</span>
			</div> -->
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