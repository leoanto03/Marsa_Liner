<style>
.ngdialog-content{
	width: 50% !important;
  	bottom: 160px !important;
  	margin: 0 auto !important;
}
</style>
<div class="wrapper-md " ng-init="FetchContainerList();">
	<div class="panel panel-default panel-default-form">
	<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel panel-default panel-default-form ">
		<div class="panel-body">
			<section widget-grid id="widget-grid">
				<div class="row">
					<article class="col-sm-12">
						<div class="panel-body">
							<form class="form-horizontal" name="rateControlAddForm" novalidate>
								<div class="row">
									<div class="col-sm-12 col-md-4 col-lg-6">
								      <fieldset>
								      <div class="form-group">
								            <label class="col-md-4 control-label">Customer<span style="color: red;">*</span></label>
								            <div class="col-md-5">
												<selectivity  list="mloList" property="rateControlData.mlo" id="mlo"></selectivity>
								            </div>
								         </div>
										<div class="form-group">
								            <label class="col-md-4 control-label">Port<span style="color: red;">*</span></label>
								            <div class="col-md-5">
												<selectivity  list="polList" property="rateControlData.pol" id="pol"></selectivity>
								            </div>
								         </div>
								         <div class="form-group">
									        <label class="col-md-4 control-label">From Date<span style="color: red;">*</span></label>       
									           <div class="col-md-5">
									               <div class='input-group date datetimepick' >
									                 <input type="text" class="form-control" ng-model="rateControlData.fromdate" placeholder="dd/mm/yyyy" id="fromdate" 
									                      />
									                  <span class="input-group-addon">
									                     <span class="glyphicon glyphicon-calendar">
									                     </span>
									                  </span>
									              </div>
									          </div>
									       </div>
									       
										<div class="form-group">
								            <label class="col-md-4 control-label">Rate Type<span style="color: red;">*</span></label>
								            <div class="col-md-5">
												<selectivity  list="typelist" property="rateControlData.rateType" id="rateType"></selectivity>
								            </div>
								         </div>
								         
								         <div class="form-group">
								            <label class="col-md-4 control-label">SHIPMENT</label>
								            <div class="col-md-5">
												<selectivity  list="termsofshipmentList" property="rateControlData.shipment" id="shipment"></selectivity>
								            </div>
								         </div>

												<div class="form-group" ng-if="portCheck">
													<label class="col-md-4 control-label">Port Type <span style="color: red;">*</span></label>
													<div class="col-md-5">
														<div class="radio radio-inline" style="padding-left: 0px;">
															<label class="i-checks"> <input type="radio"
																class="radiobox style-0"
																ng_model="rateControlData.portType"
																ng-disabled="disabled" value="D" name="portType"
																checked="checked"> <i></i> Domestic
															</label>
														</div>
														<div class="radio radio-inline">
															<label class="i-checks"> <input type="radio"
																class="radiobox style-0"
																ng_model="rateControlData.portType"
																ng-disabled="disabled" value="I" name="portType"
																checked="checked"> <i></i> International
															</label>
														</div>
													</div>
												</div>

												<div class="form-group">
													<label class="col-md-4 control-label">File Upload</label>
													<div class="col-md-6">
														<div class="input-group">
															<input type="file" class="form-control btn-primary"
																name="excelfile" ng-model="excelfile"
																onchange="angular.element(this).scope().uploadFile(this)" />

															<span class="input-group-btn ">
																<button class="btn btn-info input-sm" type="button"
																	ng-click="adduploadfiles()" data-toggle="tooltip"
																	title="Add File">
																	<i class="fa fa-plus"></i>
																</button>
															</span>
														</div>
													</div>
												</div>

												<div class="col-sm-12 col-md-12 col-lg-12c">
													<div class=""
														ng-repeat="($index,filelist) in rateControlData.fileList">
														<a id="tbnewExport{{$index}}" style="display: none"
															href="jakartaPath/{{filelist.rateControlCode}}/{{filelist.filename}}"
															download="{{filelist.filename}}"></a> {{$index+1}} ) <a
															href="jakartaPath/{{filelist.rateControlCode}}/{{filelist.filename}}"
															download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
														<button class="btn btn-default input-sm" type="button" ng-if="filelist.checkFlag"
															ng-click="deleteuploadfiles(filelist.filename,$index)"
															data-toggle="tooltip" title="Delete file">
															<i class="fa fa-trash"
																style="font-size: 24px; color: red"></i>
														</button>
													</div>

												</div>

											</fieldset>
						    	 </div>
						    	 <div class="col-sm-12 col-md-4 col-lg-6">
								      <fieldset>
                                        <div class="form-group">
								            <label class="col-md-4 control-label">Payer<span style="color: red;">*</span></label>
								            <div class="col-md-5">
												<selectivity  list="payerList" property="rateControlData.payer" id="payer"></selectivity>
								            </div>
								         </div>
										<div class="form-group">
								            <label class="col-md-4 control-label">Currency<span style="color: red;">*</span></label>
								            <div class="col-md-5">
												<selectivity  list="currencyList" property="rateControlData.currency" id="currency"></selectivity>
								            </div>
								         </div>
								         									      
									      <div class="form-group">
									        <label class="col-md-4 control-label">To Date<span style="color: red;">*</span></label>       
									           <div class="col-md-5">
									               <div class='input-group date datetimepick' >
									                 <input type="text" class="form-control" ng-model="rateControlData.todate" placeholder="dd/mm/yyyy" id="todate" 
									                      />
									                  <span class="input-group-addon">
									                     <span class="glyphicon glyphicon-calendar">
									                     </span>
									                  </span>
									              </div>
									          </div>
									       </div>
									       
									     
	       	<div class="form-group">
		        <label class="col-md-4 control-label">Ex Rate<span style="color:red;"> *</span></label>
		        <div class="col-md-5">
		         	<input type="text" class="form-control input-sm" id="exchangeRate" 
		         	name="exchangeRate" validation="required" friendly-name="Exchange Rate"
		         	ng-model="rateControlData.exchangeRate" ng-change="exchagerateCalc(rateControlData.exchangeRate)" />
		        </div>
	       </div>
	       
	       <div class="form-group">
		        <label class="col-md-4 control-label">Slot</label>
		        <div class="col-md-5">
					<selectivity  list="stackList" property="rateControlData.stack" id="stack"></selectivity>
				</div>
	       </div>
	       
	        <div class="form-group form-group-label-left" ng-if="rateControlValidate.isEdit" >
       <label class="col-md-4 control-label ">Created By</label> <input type="text" ng-model="rateControlData.createdBy" disabled="disabled"
        class="col-md-5 control-label text-left " />
      </div>
      <div class="form-group form-group-label-left" ng-if="rateControlValidate.isEdit" >
       <label class="col-md-4 control-label ">Created Dt</label> <input type="text" ng-model="rateControlData.createdDt" disabled="disabled"
        class="col-md-5 control-label text-left " />
      </div>
	       
	       									       
												       
								      </fieldset>
							     	</div>
								</div>
								<div class="row">
									<div class="col-sm-12 col-md-12 col-lg-12" style="display: -webkit-box;margin-left: 32.5%;margin-top: 2%;">
										<div class="content well">
												<div class="row" style="display: flex;justify-content: center;">
												
												<div id="handsondiv0" ng-show="addindex==0">
										<div
											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999;">
											<div id="handson0" class="handsontable"></div>
										</div>
									</div>
									
<!-- 													<div class="panel-body jarvis-content " st-table="displayedCollection" st-safe-src="containerTypeList"> -->
<!-- 													<div class="col-md-12"> -->
<!-- 														<table class="table table-bordered table-hover"> -->
<!-- 															<thead> -->
<!-- 																<tr style="background-color: #eee;"> -->
<!-- 																	<th style="text-align: center;">Cont. Type</th> -->
<!-- 														            <th style="text-align: left;">USD</th> -->
<!-- 														            <th style="text-align: left;">{{rateControlData.currency}}</th> -->
<!-- 														            <th></th> -->
<!-- 																</tr> -->
<!-- 															</thead> -->
<!-- 															<tbody ng-repeat="r in displayedCollection" > -->
<!-- 																<tr> -->
<!-- 																<td class="text-center">{{r.containertype}}</td> -->
<!-- 																<td class="col-md-3"> -->
<!-- 																	<input type="text" class="input-sm" name="rate" -->
<!-- 																		ng-change = "getCalc($index,r.rate)" ng-model="r.rate" ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0" required> -->
<!-- 																</td> -->
<!-- 																<td class="col-md-4"> -->
<!-- 																	<input type="text" class="input-sm" name="rateaed" -->
<!-- 																		ng-change = "getCalcAed($index,r.rateaed)" ng-model="r.rateaed" ng-pattern="/[0-9]+(\.[0-9][0-9]?)?/" placeholder="0.0" required> -->
<!-- 																</td> -->
<!-- 																</tr> -->
<!-- 															</tbody> -->
<!-- 														</table> -->
<!-- 													</div> -->
<!-- 													</div> -->
												</div>
										</div>
									</div>
								</div>
								<div class="form-actions">
									<div class="row">
										<div class="col-md-12">
											<button class="btn btn-success"
												ng-if="!rateControlValidate.isEdit" type="submit" ng-click="save(rateControlAddForm,rateControlData,rateControlValidate)">
												<i class="fa fa-save"></i> Save
											</button>
											<button class="btn btn-success"
												ng-if="rateControlValidate.isEdit" type="submit" ng-click="save(rateControlAddForm,rateControlData,rateControlValidate)">
												<i class="fa fa-save"></i> Update
											</button>
											<button class="btn btn-danger" ng-click="cancel()" type="button" >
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