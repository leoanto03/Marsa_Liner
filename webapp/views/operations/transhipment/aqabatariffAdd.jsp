<style>
.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
</style>
<div class="wrapper-md "><!--  ng-init="FetchContainerList();" -->
	<div class="panel panel-default panel-default-form">
		<%-- <%@include file="/views/layout/panel-header-form.jsp"%> --%>
		<div class="panel panel-default panel-default-form ">
			<div class="panel-heading panel-heading-form font-bold">
				<ol class="breadcrumb padding-left-0">
					<li><a> Finance </a></li>
					<li><a>Control Screen</a></li>
					<li><a>AQABA Tariff Add</a></li>

				</ol>
			</div>
			<div class="panel-body">
				<section widget-grid id="widget-grid">
					<div class="row">
						<article class="col-sm-12">
							<div class="panel-body">
								<form class="form-horizontal" name="aqabaAddForm"
									novalidate>
									<div class="row">
										<div class="col-sm-12 col-md-4 col-lg-6">
											<fieldset>
												<div class="form-group" ng-if="!rateControlValidate.isEdit">
													<label class="col-md-4 control-label" >Port<span
														style="color: red;">*</span></label>
													<div class="col-md-5">
														<selectivity list="polList" property="rateControlData.pol" id="pol"></selectivity>
													</div>
												</div>
												<div class="form-group" ng-if="rateControlValidate.isEdit">
													<label class="col-md-4 control-label" >Port<span style="color: red;">*</span></label>
													<div class="col-md-5">
														<label class="control-label">{{rateControlData.pol}}</label>
													</div>
												</div>

												

												<div class="form-group" ng-if="!rateControlValidate.isEdit">
													<label class="col-md-4 control-label" >Currency<span style="color: red;">*</span></label>
													<div class="col-md-5">
														<selectivity list="currencyList"
															property="rateControlData.currency" id="currency"></selectivity>
													</div>
												</div>

												<div class="form-group" ng-if="rateControlValidate.isEdit">
													<label class="col-md-4 control-label" >Currency<span style="color: red;">*</span></label>
													<div class="col-md-5">
														<label class="control-label" >{{rateControlData.currency}}
														</label>
													</div>
												</div>
												
												<div class="form-group" ng-if="!rateControlValidate.isEdit">
													<label class="col-md-4 control-label">Type<span
														style="color: red;"> *</span></label>
													<div class="col-md-5">
													<selectivity  list="typelist" property="rateControlData.type" id="type"></selectivity>
													</div>
												</div>
												
												<div class="form-group"  ng-if="rateControlValidate.isEdit">
													<label class="col-md-4 control-label"
														ng-if="rateControlValidate.isEdit">Type<span
														style="color: red;"> *</span></label>
													<div class="col-md-5">
														<label class="control-label"
															ng-if="rateControlValidate.isEdit">{{rateControlData.type}}
														</label>
													</div>
												</div>
											</fieldset>
										</div>

										<div class="col-sm-12 col-md-4 col-lg-6">
											<fieldset>
											
											<div class="form-group" ng-if="!rateControlValidate.isEdit">
													<label class="col-md-4 control-label">From Date<span
														style="color: red;">*</span></label>
													<div class="col-md-5">
														<ng-bs3-datepicker ng-model="rateControlData.fromdate"
															friendly-name="fromdate"
															id="fromdate" placeholder='dd/mm/yyyy'
															date-format="DD/MM/YYYY" />
													</div>
												</div>

												<div class="form-group" ng-if="rateControlValidate.isEdit">
													<label class="col-md-4 control-label">From Date<span
														style="color: red;">*</span></label>
													<div class="col-md-5">
														<ng-bs3-datepicker ng-model="rateControlData.fromdate"
															friendly-name="fromdate"
															id="fromdate" placeholder='dd/mm/yyyy'
															date-format="DD/MM/YYYY"
															 ng-disabled="true" />
													</div>
												</div>

												<div class="form-group" ng-if="!rateControlValidate.isEdit">
													<label class="col-md-4 control-label"
														>To Date<span style="color: red;">*</span></label>
													<div class="col-md-5">
														<ng-bs3-datepicker ng-model="rateControlData.todate"
															friendly-name="todate"
															id="todate"  placeholder='dd/mm/yyyy'
															date-format="DD/MM/YYYY"/>
													</div>
												</div>

												<div class="form-group" ng-if="rateControlValidate.isEdit">
													<label class="col-md-4 control-label">To Date<span style="color: red;">*</span></label>
													<div class="col-md-5">
														<ng-bs3-datepicker ng-model="rateControlData.todate"
															friendly-name="todate"
															id="todate" placeholder='dd/mm/yyyy'
															date-format="DD/MM/YYYY" />
													</div>
												</div>
												
												<!-- <div class="form-group"ng-if="!rateControlValidate.isEdit">
													<label class="col-md-4 control-label">Container Type<span
														style="color: red;">*</span></label>
													<div class="col-md-5">
														<selectivity list="containertypetypelist" property="rateControlData.containertypew"
														 id="containertypew"></selectivity>
													</div>
												</div>

												<div class="form-group" ng-if="rateControlValidate.isEdit">
													<label class="col-md-4 control-label">Container Type<span
														style="color: red;">*</span></label>
													<div class="col-md-5">
														<label class="control-label"
															ng-if="rateControlValidate.isEdit">{{rateControlData.containertypew}}
														</label>
													</div>
												</div> -->
												
												<div class="form-group"ng-if="!rateControlValidate.isEdit">
													<label class="col-md-4 control-label">Customer Category<span
														style="color: red;">*</span></label>
													<div class="col-md-5">
														<selectivity list="cusCategorytypelist" property="rateControlData.cusCategory"
														 id="cusCategory"></selectivity>
													</div>
												</div>

												<div class="form-group" ng-if="rateControlValidate.isEdit">
													<label class="col-md-4 control-label">Customer Category<span
														style="color: red;">*</span></label>
													<div class="col-md-5">
														<label class="control-label"
															ng-if="rateControlValidate.isEdit">{{rateControlData.cusCategory}}
														</label>
													</div>
												</div>
											
											</fieldset>
										</div>
										
										<!-- <div class="col-sm-12 col-md-4 col-lg-6">
											<fieldset>
												
											</fieldset>
										</div> -->
										
									</div>
									<div class="row">
										<div class="col-sm-12 col-md-12 col-lg-12">
											<div class="content well">
												<div class="row padding-top-15">
													<div class="panel-body jarvis-content "
														st-table="displayedCollection"
														st-safe-src="containerTypeList">
														<div class="col-md-12">
															<table class="table table-bordered">
																<thead>
																	<tr style="background-color: #eee;">
																		<th style="text-align: center;">Cont. Type</th>
																		<th style="text-align: left;">JOD</th>
																		<!-- <th style="text-align: left;">{{rateControlData.currency}}</th> -->
																		<th></th>
																	</tr>
																</thead>
																<tbody ng-repeat="r in displayedCollection">
																	<tr>
																		<td class="text-center">{{r.containertype}}</td>
																		<td class="col-md-3" ng-if="!r.isEdit"><input type="text"
																			class="input-sm" name="rate"  
																			ng-change="getCalc($index,r.rate)" ng-model="r.rate"
																			validation="required|numeric" ng-pattern-restrict="^[0-9\.]+$" 
																			placeholder="0.0" ></td>
																			
																		<td class="col-md-3" ng-if="r.isEdit"><input type="text"
																			class="input-sm" name="rate" 
																			ng-change="getCalc($index,r.rate)" ng-model="r.rate"
																			validation="required|numeric" ng-pattern-restrict="^[0-9\.]+$" 
																			placeholder="0.0" readonly="readonly" ></td>
																		<!-- <<td class="col-md-4">
																	<input type="text" class="input-sm" name="rateaed"
																		ng-change = "getCalcAed($index,r.rateaed)" ng-model="r.rateaed" ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0" required>
																</td> -->
																	</tr>
																</tbody>
															</table>
														</div>
													</div>
												</div>
											</div>
										</div>
									</div>
									<div class="form-actions">
										<div class="row">
											<div class="col-md-12">
												<button class="btn btn-success"
													ng-if="!rateControlValidate.isEdit" type="submit"
													ng-click="save(aqabaAddForm,rateControlData,rateControlValidate)">
													<i class="fa fa-save"></i> Save
												</button>
												<button class="btn btn-success"
													ng-if="rateControlValidate.isEdit" type="submit"
													ng-click="save(aqabaAddForm,rateControlData,rateControlValidate)">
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