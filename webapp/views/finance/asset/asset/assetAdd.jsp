<style>
#assetTrackDetails thead tr:first-child {
	color: #000 !important;
	position: absolute !important;
}

#assetTrackDetails tbody tr:first-child td {
	padding-top: 35px !important;
}
.nav-justified>li, .nav-tabs.nav-justified>li {
    background-color: #3B8A8A;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
	<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body padding-top-10">			
			<form class="form-horizontal" name="assetForm" novalidate method="post">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="col-sm-6 col-md-6 col-lg-6">
								<div class="form-group">
									<label class="col-md-4 control-label"> Asset No</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											name="Asset No" data-ng-model="assetMasterData.assetNo" disabled>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Asset Name</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm"
											name="Asset Name" data-ng-model="assetMasterData.assetName" 
											validation="required" friendly-name="Asset Name">
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Category <span class="font-red"> *</span></label>
									<div class="col-md-7">
										
										<selectivity list="categoryList"
											property="assetMasterData.categoryNo" id=""
											ng-model="assetMasterData.categoryNo" name="categoryNo"
											form-name="assetForm" validation="required"
											friendly-name="Category"></selectivity>
									</div>
								</div>
								
							</div>
	
							<div class="col-sm-6 col-md-6 col-lg-6">
								
								<div class="form-group">
									<label class="col-md-4 control-label"> No of Similar Asset</label>
									<div class="col-md-7">
										<input type="text"
											class="form-control input-sm text" name="quantity"
											data-ng-model="assetMasterData.noOfSimilarAsset" />
									</div>
								</div>
								
								<div class="form-group">
									<label class="col-md-4 control-label"> Company<span class="font-red"> *</span></label>
									<div class="col-md-7">
										<selectivity list="companyList"
											property="assetMasterData.companyId" id=""
											ng-model="assetMasterData.companyId" name="companyId"
											form-name="assetForm" validation="required"
											friendly-name="Company"></selectivity>
									</div>
								</div>
							</div> <!-- /col-sm-6 -->
						</fieldset>
					</div> <!-- /col-sm-12 -->
				</div><!-- /row -->
	
				<br>
				<tabset justified="true" class="tab-container">  
				<tab heading="Asset Details" id="assetTrackDetails"> <br>	
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
							<div class="col-sm-6 col-md-6 col-lg-6">
								
								<div class="form-group">
									<label class="col-md-3 control-label"> Asset Account<span class="font-red"> *</span></label>
									<div class="col-md-6">
										<selectivity list="accountHeadList"
											property="assetMasterData.accountHeadCode" id="accounthead"
											ng-model="assetMasterData.accountHeadCode" name="accounthead"
											form-name="assetForm" validation="required"
											friendly-name="Asset Account">
										</selectivity>
									</div>
								</div>
								
								<div class="form-group">
										
										<label class="col-md-3 control-label"> Description
										</label>
										<div class="col-md-9">
											<textarea class="form-control input-sm" style="resize: none; width: 285px;"
												name="description"
												data-ng-model="assetMasterData.description"></textarea>
										</div>
								</div>
							</div>
							<div class="col-sm-6 col-md-6 col-lg-6">
								
								<div class="form-group">
											<label class="col-md-3 control-label"> Quantity</label>
											<div class="col-md-6">
												<input type="text" class="form-control input-sm text-right"
													name="Asset No" data-ng-model="assetMasterData.quantity" 
													validation="required" friendly-name="Quantity" >
											</div>
								</div>
								<div class="form-group">
							        <label class="col-md-3 control-label">Capitalisation Date</label>
							        <div class="col-md-6">
							          	<ng-bs3-datepicker data-ng-model="assetMasterData.capitalisationDate" name="Capitalisation Date" id="capitalisationDatetxt"
							          	validation="required" friendly-name="Capitalisation Date"/>
							        </div>
						     	</div>
								
							</div>
					</div>
				</div>
				</tab> 
				<tab heading="Vendor Detail"> 
				<br>
					<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
							<div class="col-sm-6 col-md-6 col-lg-6">
								<div class="form-group">
									<label class="col-md-3 control-label"> Supplier<span class="font-red"> *</span></label>
									<div class="col-md-6">
										<selectivity list="supplierList"
											property="assetMasterData.supplierCode" id="supplier"
											ng-model="assetMasterData.supplierCode" name="supplier"
											form-name="assetForm" validation="required"
											friendly-name="Supplier">
										</selectivity>
									</div>
								</div>
								
								<div class="form-group">
									<label class="col-md-3 control-label"> Purchase type<span class="font-red"> *</span></label>
									<div class="col-md-6">
										<selectivity list="purchaseTypeList"
											property="assetMasterData.purchaseType" id="purchaseType"
											ng-model="assetMasterData.purchaseType" name="purchaseType"
											form-name="assetForm" validation="required"
											friendly-name="Asset Account">
										</selectivity>
									</div>
								</div>
								
								<div class="form-group">
									<label class="col-md-3 control-label"> Party Invoice No.</label>
									<div class="col-md-6">
												<input type="text" class="form-control input-sm" name="Party Invoice No"
													friendly-name="Party Invoice No"
												data-ng-model="assetMasterData.partyInvoiceNo" >
									</div>
								</div>
								
								<div class="form-group">
							        <label class="col-md-3 control-label">Party inv Date</label>
							        <div class="col-md-6">
							          	<ng-bs3-datepicker data-ng-model="assetMasterData.partyInvoiceDate" name="Capitalisation Date" id="capitalisationDatetxt"
							          	validation="required"	friendly-name="Party Invoice Date" />
							        </div>
						     	</div>
						  </div>
						  <div class="col-sm-6 col-md-6 col-lg-6">
								<div class="form-group">
									<label class="col-md-3 control-label"> Currency<span class="font-red"> *</span></label>
									<div class="col-md-6">
										<selectivity list="currencyList"
											property="assetMasterData.currencyCode" id="currency"
											ng-model="assetMasterData.currencyCode" name="currency"
											form-name="assetForm" validation="required"
											friendly-name="Currency">
										</selectivity>
									</div>
								</div>
								
								<div class="form-group">
									<label class="col-md-3 control-label"> Exchange Rate<span class="font-red"> *</span></label>
									<div class="col-md-6">
												<input type="text" class="form-control input-sm text-right"
													name="Exchange Rate" data-ng-model="assetMasterData.exchangeRate"
													validation="required"	friendly-name="Exchange Rate" ng-pattern-restrict="^\d+(?:\.\d{0,3})?$">
									</div>
								</div>
								
								<div class="form-group">
									<label class="col-md-3 control-label"> Total TC Amount<span class="font-red"> *</span></label>
									<div class="col-md-6">
												<input type="text" class="form-control input-sm text-right"
													name="TC Amount" data-ng-model="assetMasterData.totalTCAmount" ng-keyup="calculateBCAmount(assetMasterData.totalTCAmount)"
													validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=Total TC Amount Should be 2 digit|required"	friendly-name="TC Amount">
									</div>
								</div>
								
								<div class="form-group">
									<label class="col-md-3 control-label"> Total BC Amount<span class="font-red"> *</span></label>
									<div class="col-md-6">
												<input type="text" class="form-control input-sm text-right"
													name="BC Amount" data-ng-model="assetMasterData.totalBCAmount" ng-keyup="calculateEXrate(assetMasterData.totalBCAmount)"
													validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=Total BC Amount Should be 2 digit|required"	friendly-name="BC Amount" >
									</div>
								</div>
								
								
								
						  </div>
						</div>
					</div>
				</tab> 
				<!-- <tab heading="Depreciation">
				<br>
					<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
							<div class="col-sm-4 col-md-4 col-lg-4">
								<div class="form-group">
									<label class="col-md-5 control-label"> Asset useful period<span class="font-red"> *</span></label>
									<div class="col-md-6">
												<input type="text" class="form-control input-sm"
													name="Asset useful period" data-ng-model="assetMasterData.assetUsefulPeriod"
													validation="required"	friendly-name="Asset useful period" >
									</div>
								</div>
							</div>
							<div class="col-sm-4 col-md-4 col-lg-4">
								<div class="form-group">
									<label class="col-md-3 control-label"> Start Date<span class="font-red"> *</span></label>
									<div class="col-md-6">
											<ng-bs3-datepicker data-ng-model="assetMasterData.depStartDate" name="depStartDate" 
											id="depStartDate" validation="required"	friendly-name="Dep. Start Date" />
             									
            						</div>
								</div>
							</div>
							<div class="col-sm-4 col-md-4 col-lg-4">
								<div class="form-group">
									<label class="col-md-3 control-label"> End Date<span class="font-red"> *</span></label>
									<div class="col-md-6">
										<ng-bs3-datepicker data-ng-model="assetMasterData.depEndDate" name="depEndDate" 
										id="depEndDate" validation="required"	friendly-name="Dep. End Date"/>
             									
            						</div>
								</div>
							</div>
						  </div>
					  </div>
					  	<div class="row"></div>
				</tab>  -->
				 <tab heading="Appreciation/Depreciation"> <br>
				<div id="content">
					<section data-widget-grid id="widget-grid">
						<div class="row">
							<article class="col-sm-12">
								<div data-jarvis-widget id="standard-datatable-widget">
									<div role="content">
										<div class="widget-body no-padding">
											<div
												class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid ui-corner-all"
												data-st-table="displayedCollectionAppreciation"
												data-st-safe-src="rowCollectionAppreciation">
												<table id="dt_basic"
													class="table table-striped table-bordered table-hover dataTable no-footer"
													role="grid" aria-describedby="dt_basic_info">
													<thead class="dataTables-Main-Head">
														<tr>															
															<th class="sorting width_10" st-sort="valuationType">Valuation
																Type</th>
															<th class="sorting width_10" st-sort="computationMethod">Computation
																Method</th>
															<th class="sorting width_10" st-sort="aggressiveFactor">Aggressive/
																Degressive Factor</th>
															<th class="sorting width_10" st-sort="method">Method</th>
															<th class="sorting width_10" st-sort="noOfDepreciation">No.Of
																Depreciation/ Appreciation</th>
															<th class="sorting width_10" st-sort="periodLength">Period
																Length</th>
															<th class="sorting width_10" st-sort="endingDate">Ending
																Date</th>
														</tr>
													</thead>
													<tbody class="dataTables-Main-Body">
														<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
															ng-repeat="assetApprDetail in displayedCollectionAppreciation">															
															<td>{{assetApprDetail.valuationType}}</td>
															<td>{{assetApprDetail.computationMethod}}</td>
															<td>{{assetApprDetail.aggressiveFactor}}</td>
															<td>{{assetApprDetail.method}}</td>
															<td>{{assetApprDetail.noOfDepreciation}}</td>
															<td>{{assetApprDetail.periodLength}}</td>
															<td>{{assetApprDetail.endingDate}}</td>
														</tr>
													</tbody>
												</table>
												<div class="dt-toolbar-footer"
													data-smart-include="views/layout/toolbar-footer.tpl"></div>
											</div>
										</div>
										<!-- end widget content -->
									</div>
									<!-- end widget div -->
								</div>
								<!-- end widget -->
							</article>
							<!-- WIDGET END -->
						</div>
					</section>
				</div>
				</tab>
				<tab heading="Asset Valuation"> <br>
				<div id="content">
					<section data-widget-grid id="widget-grid">
						<div class="row">
							<article class="col-sm-12">
								<div data-jarvis-widget id="standard-datatable-widget">
									<div role="content">
										<div class="widget-body no-padding">
											<div
												class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid ui-corner-all"
												data-st-table="displayedCollectionAppreciate"
												data-st-safe-src="rowCollectionAppreciate">
												<table id="dt_basic"
													class="table table-striped table-bordered table-hover dataTable no-footer"
													role="grid" aria-describedby="dt_basic_info">
													<thead class="dataTables-Main-Head">
														<tr>															
															
															<th class="sorting width_10" st-sort="valuationType">Amount Appreciated</th>
															<th class="sorting width_10" st-sort="valuationType">Amount Depreciated</th>
															<th class="sorting width_10" st-sort="valuationType">Current Value</th>															
															<th class="sorting width_10" st-sort="method">Factor%</th>
															<th class="sorting width_10" st-sort="noOfDepreciation">After Valuation</th>
																													
														</tr>
													</thead>
													<tbody class="dataTables-Main-Body">
														<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
															ng-repeat="assetApprDep in displayedCollectionAppreciate">															
															
															<td>{{assetApprDep.amtaggr}}</td>
															<td>{{assetApprDep.amtdep}}</td>
															<td>{{assetApprDep.currValue}}</td>
															<td>{{assetApprDep.aggressiveFactor}}</td>
															<td>{{assetApprDep.afterValuation}}</td>
														
														</tr>
													</tbody>
												</table>
												<div class="dt-toolbar-footer"
													data-smart-include="views/layout/toolbar-footer.tpl"></div>
											</div>
										</div>
										<!-- end widget content -->
									</div>
									<!-- end widget div -->
								</div>
								<!-- end widget -->
							</article>
							<!-- WIDGET END -->
						</div>
					</section>
				</div>
				</tab>
				</tabset>
			
	
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button"
								data-ng-click="submit(assetForm,assetMasterData)"
								data-ng-if="!isEdit">
								<i class="fa fa-save"></i>
								Save
							</button>
	
							<button class="btn btn-success" type="button"
								data-ng-click="update(assetForm,assetMasterData);"
								data-ng-if="isEdit == true">
								<i class="fa fa-save"></i>
								Update
							</button>
	
							<button class="btn btn-info" type="button"
								data-ng-click="resetedit(assetForm)"
								data-ng-if="isEdit == true">
								<i class="fa fa-undo"></i>
								Reset
							</button>
	
							<button class="btn btn-info" type="button"
								data-ng-click="reset(assetForm)" data-ng-if="!isEdit">
								<i class="fa fa-undo"></i>
								Reset
							</button>
	
							<button class="btn btn-danger" type="button"
								data-ng-click="cancel();">
								<i class="fa fa-close"></i>
								Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div> <!-- /panel-body -->			
	</div> <!-- /panel-default-form -->
</div> <!-- /wrapper-md -->