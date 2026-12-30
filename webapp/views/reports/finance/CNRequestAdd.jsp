<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel panel-default panel-default-form">
			<%@include file="/views/layout/panel-header-form.jsp"%>



		</div>

		<div class="panel-body">
			<form class="form-horizontal" name="AssetMasterForm" novalidate>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							<div class="form-group" ng-show="!edit && !disputesr">
								<label class="col-md-4 control-label">Invoice No</label>
								<div class="col-md-5">
									<div id="invoice"
										class="selectivity-input example-input selectivity-slot invoiceNo">
										<input type="text"
											class="input-sm selectivity-single-select-input"
											nextvalue="validFromDate">
									</div>
									<!-- <selectivity list="invoiceNoList"
										property="cnReq.invoiceNo" id="invoiceNo"
										object="invoiceNo"></selectivity> -->
								</div>
							</div>
							<div class="form-group" ng-if="edit && !disputesr">
								<label class="col-md-4 control-label">Invoice No</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.invoiceNo"></label>
								</div>
							</div>
							<div class="form-group" ng-if="disputesr && edit">
								<label class="col-md-4 control-label">Invoice No</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.invoiceNo"></label>
								</div>
							</div>
							<!-- invoice label -->
							<div class="form-group" >
								<label class="col-md-4 control-label">Invoice No</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.invoiceNo"></label>
								</div>
							</div>
						<!-- invoice label -->
							
							
							<div class="form-group">
								<label class="col-md-4 control-label">Invoice Amount</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.invoiceAmount"></label>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Date Raised</label>
								<div class="col-md-5">
									<div class="input-group input-append date" id="date_raised">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy" ng-model="cnReq.dateRaised"
											name="dateRaised" id="dateRaised"> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">

								<label class="col-md-4 control-label">Customer</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.mlo"></label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Payer</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.payer"></label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Invoice Date
									Issued</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.invoiceDate"></label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Quotation No</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.quoNo"></label>
								</div>
							</div>
							
								<div class="form-group">
								<label class="col-md-4 control-label">Bl No</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.blNumber"></label>
								</div>
							</div>
							<!-- 	<div class="form-group">
								<label class="col-md-4 control-label">Rebilled Invoice
									No</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.rebInvNo"></label>
								</div>
							</div> -->

							<div class="form-group">
								<label class="col-md-4 control-label">Sailing Date</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.shipDate"></label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">Service</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.service"></label>
								</div>
							</div>
							<!-- <div class="form-group">
								<label class="col-md-4 control-label">Vessel</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.vessel"></label>
								</div>
							</div> -->
							<div class="form-group">
								<label class="col-md-4 control-label">Voyage</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.voyage"></label>
								</div>
							</div>
							<!-- 	<div class="form-group">
								<label class="col-md-4 control-label">Currency</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.currencyCode"></label>
								</div>
							</div> -->


							<div class="form-group">
								<label class="col-md-4 control-label">POL</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.pol"></label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">POD</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.pod"></label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">FPOD</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.fpod"></label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">File Upload   <span style="color:red;">*</span></label>
								<div class="col-md-5">
									<div class="input-group">
										<input type="file" class="form-control btn-primary"
											name="excelfile"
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
								<div class="col-md-3"></div>
							</div>



							<div class="form-group">
								<label class="col-md-4 control-label"></label>
								<div class="col-md-7">
									<div class="" ng-repeat="(tIndex, filelist) in cnReq.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
										<div ng-if="filelist.cnno!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
												style="color: green">{{filelist.filename}}</a>
										</div>

										<div ng-if="filelist.cnno==''">
											{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(filelist.filename)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash"></i>
											</button>
										</div>
									</div>
								</div>
							</div>



							<!-- 

							<table border="1" style="margin-left: 88px;">
								<thead>
									<tr>
										<th colspan=1 class="width_13 text-center">Description of
											Charges</th>
										<th colspan=1 class="width_10 text-center">Amount-US$</th>

									</tr>
								</thead>
								<tbody ng-repeat="(trIndex, row) in cnReq.actualInvtables"
									ng-controller="cnRequesttablectrl">
									<tr>

										<td>
											<div class="row">
												<div class="col-xs-12">
													<input type="text" class="form-control input-sm"
														name="narration" data-ng-model="row.narration" disabled
														name="narration{{trIndex}}" validation="required"
														friendly-name="{{ 'Row' + $index + '(Narration)'}}" />

												</div>
											</div>
										</td>

										<td class="width_10">
											<div class="row">
												<div class="col-xs-12">
													<input type="text" class="form-control input-sm text-right"
														data-ng-model="row.bcamount" step="0.01" disabled
														ng-blur="tcamountCalculation(row.bcamount,trIndex,row)"
														name="bcamount{{trIndex}}"
														validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
														friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" />
												</div>


											</div>
										</td>

									</tr>
								</tbody>
							</table>
 -->




						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>

							<!-- <div class="form-group">
								<label class="col-md-4 control-label">POL</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.pol"></label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">POD</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.pod"></label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label">FPOD</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.fpod"></label>
								</div>
							</div> -->


							<div class="form-group" ng-if="cnReq.caCount=='1' ">
								<label class="col-md-4 control-label">Revised BillNo </label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.newBl"></label>

								</div>
							</div>





							<div class="form-group" ng-if="cnReq.caCount=='1'">
								<label class="col-md-4 control-label"></label>
								<div class="col-md-5">
									<label> POL : </label> <label class="control-label"
										ng-bind="cnReq.newPol"></label> &nbsp &nbsp &nbsp &nbsp &nbsp
									&nbsp &nbsp &nbsp <label> POD : </label><label
										class="control-label" ng-bind="cnReq.newPod"> </label><br />

								</div>
							</div>


							<!-- <div class="form-group">
								<label class="col-md-4 control-label">Rebilled Invoice
									No</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.rebInvNo"></label>
								</div>
							</div>
 -->
							<div class="form-group"
								ng-if=" userId =='E312' || userId=='M001' || userId=='E640' || userId=='E1447' || userId=='E276' || userId=='E557' || userId=='E461' || userId=='E792' || userId=='E896' || userId=='E898' || userId=='E726' || userId=='E787' ">
								<label class="col-md-4 control-label">Revised Quotation
									No</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="revQuo"
										ng-model="cnReq.revQuo"
										ng-change="change(cnReq.invoiceNo,cnReq.revQuo)" id="quotNo">
								</div>
							</div>
							<div class="form-group"
								ng-if=" userId !='E312' && userId !='M001' && userId!='E640' &&  userId!='E1447' && userId!='E276' && userId!='E557' && userId!='E461' && userId=='E792' && userId=='E896' && userId=='E898' &&  userId=='E726' &&  userId=='E787' ">
								<label class="col-md-4 control-label">Revised Quotation
									No</label>
								<div class="col-md-5">
									<input type="text" class="form-control  input-sm" name="revQuo"
										ng-model="cnReq.revQuo"
										ng-change="change(cnReq.invoiceNo,cnReq.revQuo)" id="quotNo"
										disabled>
								</div>
							</div>

							<!-- ng-if="cnReq.cnType == null" -->
							<!-- <div class="form-group">
								<label class="col-md-4 control-label">CN Type</label>
								<div class="col-md-5">
									<selectivity list="cnTypeList" property="cnReq.cnType"
										id="cnType" object="cnType"></selectivity>
								</div>
							</div> -->

							<!-- ng-if="cnReq.cnType != null && cnflag == false" -->

							<!-- <div class="form-group" >
								<label class="col-md-4 control-label">CN Type</label>
								<div class="col-md-5">
									<selectivity list="cnTypeList" property="cnReq.cnType"
										id="cnType" object="cnType"></selectivity>
								</div>
							</div> -->

							<!-- ng-if="cnReq.cnType != 'null' && cnflag == true" -->


							<div class="form-group">
								<label class="col-md-4 control-label">CA Number</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.canumber"></label>
								</div>
							</div>
								
							<div class="form-group">
								<label class="col-md-4 control-label">CN Type <span style="color:red;">*</span> </label>
								<div class="col-md-5">
									<selectivity list="cnTypeList" property="cnReq.cnType"
										id="cnType" object="cnType"></selectivity>
								</div>
							</div>
							


							<div class="form-group"
								ng-if="cnReq.cnType=='F'  && (userId=='M001' || userId=='E151' || userId=='E276' ||  userId=='E458' || userId=='E527' || userId=='E312' ||  userId=='E307')">
								<label class="col-md-4 control-label">Rebill Invoice</label>
								<div class="col-md-5">

									<label> <input type="radio" ng-model="cnReq.rebill" ng-change="enRebill(cnReq.rebill)"
										value="Yes"> Yes
									</label> <label> <input type="radio" ng-model="cnReq.rebill" ng-change="enRebill(cnReq.rebill)
										value="No"> No
									</label><br />



								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Category Of CN  <span style="color:red;">*</span></label>
								<div class="col-md-5">
									<selectivity list="catCNList" property="cnReq.catCN" id="catCN"
										object="catCN"></selectivity>
								</div>
							</div>
							<div class="form-group">
					<label class="col-md-4 control-label">Detailed Explanation For The CN Request <span style="color:red;">*</span></label>
								<div class="col-md-5">
									<textarea rows="2" cols="35" name="expCN"
										class="form-control input-sm resize-vertical"
										ng-model="cnReq.expCN" maxlength="250"></textarea>
								</div>
							</div>



							<!-- <div class="form-group"
								ng-if="userId=='E640' || userId=='E276' || userId=='E557' || userId=='E461' || userId=='E792'">
								<label class="col-md-4 control-label">Pricing Comments</label>
								<div class="col-md-5">
									<textarea rows="2" cols="35" name="priCom"
										class="form-control input-sm resize-vertical"
										ng-model="cnReq.priCom" maxlength="250"></textarea>
								</div>
							</div>


							<div class="form-group"
								ng-if="userId!='E640' &&  userId!='E276' && userId!='E557' && userId!='E461' || userId=='E792' ">
								<label class="col-md-4 control-label">Pricing Comments</label>
								<div class="col-md-5">
									<textarea rows="2" cols="35" name="priCom"
										class="form-control input-sm resize-vertical"
										ng-model="cnReq.priCom" maxlength="250" disabled></textarea>
								</div>
							</div> -->




							<!-- <div class="form-group"
								ng-if="userId=='E640' || userId=='E276' || userId=='E557' || userId=='E461' || userId=='E792'">
								<label class="col-md-4 control-label">Penalty</label>
								<div class="col-md-5">
									<input type="text" name="penalty" id="penalty"
										class="form-control input-sm resize-vertical"
										ng-model="cnReq.penalty" maxlength="250">
									</textarea>
								</div>
							</div>


							<div class="form-group"
								ng-if="userId!='E640' &&  userId!='E276' && userId!='E557' && userId!='E461' || userId=='E792'">
								<label class="col-md-4 control-label">Penalty</label>
								<div class="col-md-5">
									<input type="text" name="penalty" id="penalty"
										class="form-control input-sm resize-vertical"
										ng-model="cnReq.penalty" maxlength="250" disabled>
									</textarea>
								</div>
							</div> -->


							<div class="form-group"
								ng-if="userId=='E640' || userId=='E1447' || userId=='E276' || userId=='E557' || userId=='E461' || userId=='E792'">
								<label class="col-md-4 control-label">Payer</label>
								<div class="col-md-5">


									<selectivity list="payerList" property="cnReq.penaltypayer"
										id="penaltypayer_id" object="penaltypayer"
										ng-model="cnReq.penaltypayer" name="penaltypayer_id"
										form-name="creditNoteForm"></selectivity>


								</div>
							</div>
							
							



							<div class="form-group" 
								ng-if="userId!='E640' &&  userId!='E1447' &&  userId!='E276' && userId!='E557' && userId!='E461' || userId=='E792'">
								<label class="col-md-4 control-label">Payer</label>
								<div class="col-md-5">

									<selectivity list="payerList" property="cnReq.penaltypayer"
										id="penaltypayer_id" object="penaltypayer"
										ng-model="cnReq.penaltypayer" name="penaltypayer_id"
										disabled="true" form-name="creditNoteForm"></selectivity>
								</div>
							</div>
							
							<div class="form-group" style= "display:none;" >
								<label class="col-md-4 control-label">payer code </label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.penaltypayer"></label>

								</div>
							</div>
							

							<!-- 	<div class="form-group">
								<label class="col-md-4 control-label">Requesting Office</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="reqFee"
										ng-model="cnReq.reqFee">
								</div>
							</div> -->
							<div class="form-group">
								<label class="col-md-4 control-label">Department  <span style="color:red;">*</span></label>
								<div class="col-md-5">
									<!-- 	<input type="text" class="form-control input-sm"
										name="department" ng-model="cnReq.department"> -->

									<selectivity list="departmentList" ng-model="cnReq.department"
										name="department" property="cnReq.department" id="department"
										object="department"></selectivity>
								</div>
							</div>
							<!-- 	<div class="form-group">
								<label class="col-md-4 control-label">Exchange Rate</label>
								<div class="col-md-5">
									<label class="control-label" ng-bind="cnReq.exchangeRate"></label>
								</div>
							</div> -->
							<div class="form-group">
								<label class="col-md-4 control-label">Person  <span style="color:red;">*</span></label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" name="person"
										ng-model="cnReq.person">
								</div>

							</div>



							<div class="form-group">
								<label class="col-md-4 control-label"></label>
								<div class="col-md-5"></div>

							</div>


							<div class="form-group">
								<label class="col-md-4 control-label"></label>
								<div class="col-md-5"></div>

							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"></label>
								<div class="col-md-5"></div>

							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"></label>
								<div class="col-md-5"></div>

							</div>


							<div class="form-group">
								<label class="col-md-4 control-label"></label>
								<div class="col-md-5"></div>

							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"></label>
								<div class="col-md-5"></div>

							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"></label>
								<div class="col-md-5"></div>

							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"></label>
								<div class="col-md-5"></div>

							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"></label>
								<div class="col-md-5"></div>

							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"></label>
								<div class="col-md-5"></div>

							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"></label>
								<div class="col-md-5"></div>

							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"></label>
								<div class="col-md-5"></div>

							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"></label>
								<div class="col-md-5"></div>

							</div>

							<div class="form-group">



								<!-- 
								ng-if="cnReq.rebill=='Yes'"

								<table border="1" style="margin-left: 126px;">
									<thead>
										<tr>
											<th colspan=1 class="width_13 text-center">Description
												of Charges</th>
											<th colspan=1 class="width_10 text-center">Amount-US$</th>

										</tr>
									</thead>
									<tbody ng-repeat="(trIndex, row) in cnReq.rebillInvtables"
										ng-controller="cnRequesttablectrl">
										<tr>

											<td>
												<div class="row">
													<div class="col-xs-12">
														<input type="text" class="form-control input-sm"
															name="narration" data-ng-model="row.narration" disabled
															name="narration{{trIndex}}" validation="required"
															friendly-name="{{ 'Row' + $index + '(Narration)'}}" />

													</div>
												</div>
											</td>

											<td class="width_10">
												<div class="row">
													<div class="col-xs-12">
														<input type="text"
															class="form-control input-sm text-right"
															data-ng-model="row.bcamount" step="0.01" disabled
															ng-blur="tcamountCalculation(row.bcamount,trIndex,row)"
															name="bcamount{{trIndex}}"
															validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
															friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" />
													</div>


												</div>
											</td>

										</tr>
									</tbody>
								</table> -->
							</div>
						</fieldset>
					</div>


					<div class="col-sm-12 col-md-12 col-lg-12">



						<div class="col-sm-12 col-md-12 col-lg-6">
							<fieldset>

								<div class="form-group">


									<table border="1" style="margin-left: 88px;">
										<thead>
											<tr>
												<th colspan=1 class="width_13 text-center">Description
													of Charges</th>
												<th colspan=1 class="width_10 text-center">Amount-US$</th>

											</tr>
										</thead>
										<tbody ng-repeat="(trIndex, row) in cnReq.actualInvtables"
											ng-controller="cnRequesttablectrl">
											<tr>

												<td>
													<div class="row">
														<div class="col-xs-12">
															<input type="text" class="form-control input-sm"
																name="narration" data-ng-model="row.narration" disabled
																name="narration{{trIndex}}" validation="required"
																friendly-name="{{ 'Row' + $index + '(Narration)'}}" />

														</div>
													</div>
												</td>

												<td class="width_10">
													<div class="row">
														<div class="col-xs-12">
															<input type="text"
																class="form-control input-sm text-right"
																data-ng-model="row.bcamount" step="0.01" disabled
																ng-blur="tcamountCalculation(row.bcamount,trIndex,row)"
																name="bcamount{{trIndex}}"
																validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
																friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" />
														</div>


													</div>
												</td>

											</tr>
										</tbody>
									</table>



								</div>

							</fieldset>
						</div>


						<div class="col-sm-12 col-md-12 col-lg-6">
							<fieldset>








								<div class="form-group">




									<!-- ng-if="cnReq.rebill=='Yes'"
 -->
									<table border="1" style="margin-left: 126px;">
										<thead>
											<tr>
												<th colspan=1 class="width_13 text-center">Description
													of Charges</th>
												<th colspan=1 class="width_10 text-center">Amount-US$</th>

											</tr>
										</thead>
										<tbody ng-repeat="(trIndex, row) in cnReq.rebillInvtables"
											ng-controller="cnRequesttablectrl">
											<tr>

												<td>
													<div class="row">
														<div class="col-xs-12">
															<input type="text" class="form-control input-sm"
																name="narration" data-ng-model="row.narration" disabled
																name="narration{{trIndex}}" validation="required"
																friendly-name="{{ 'Row' + $index + '(Narration)'}}" />

														</div>
													</div>
												</td>

												<td class="width_10">
													<div class="row">
														<div class="col-xs-12">
															<input type="text"
																class="form-control input-sm text-right"
																data-ng-model="row.bcamount" step="0.01" disabled
																ng-blur="tcamountCalculation(row.bcamount,trIndex,row)"
																name="bcamount{{trIndex}}"
																validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
																friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" />
														</div>


													</div>
												</td>

											</tr>
										</tbody>
									</table>
								</div>


							</fieldset>
						</div>










					</div>




					<div class="col-sm-12 col-md-12 col-lg-12"
						style="padding-left: 222px; padding-right: 180px;">
						<fieldset>







							<table class="table table-striped b-t b-light">
								<thead>
									<tr>
										<th colspan=1 class="width_13 text-center">Account Head</th>
										<th colspan=1 class="width_13 text-center">Narration</th>
										<th colspan=1 class="width_10 text-center">Invoice Amount</th>
										<th colspan=1 class="width_10 text-center">Rebill Amount</th>
										<th colspan=1 class=" width_10 text-center">Difference
											Amount</th>

										<th colspan=1 class=" width_10 text-center">Profit Loss</th>

									</tr>
								</thead>
								<tbody ng-repeat="(trIndex, row) in cnReq.difftables"
									ng-controller="cnRequesttablectrl">

									<tr ng-if="row.narration == 'Total'">




										<td style="background-color: #439ce3; color: ghostwhite;"><b><label
												class="control-label"><b>{{row.surchargeId}}</b></label></b></td>

										<td style="background-color: #439ce3; color: ghostwhite;"><label
											class="control-label"><b>{{row.narration}}</b></label></td>

										<td style="background-color: #439ce3; color: ghostwhite;"><label
											class="control-label"><b>{{row.oldBcamount}}</b></label></td>


										<td class="width_10"
											style="background-color: #439ce3; color: ghostwhite;"><label
											class="control-label"> <b>{{row.newBcamount}}</b></label></td>
										<td style="background-color: #439ce3; color: ghostwhite;"><label
											class="control-label"><b>{{row.diff}}</b></label></td>
										<td style="background-color: #439ce3; color: ghostwhite;"><label
											class="control-label"><b>{{row.profitLoss}}</b></label></td>


									</tr>



									<tr ng-if="row.narration != 'Total'">




										<td><label class="control-label"
											ng-bind="row.surchargeId"></label></td>

										<td><label class="control-label" ng-bind="row.narration"></label></td>

										<td><label class="control-label"
											ng-bind="row.oldBcamount"></label></td>


										<td class="width_10"><label class="control-label"
											ng-bind="row.newBcamount"></label></td>
										<td><label class="control-label" ng-bind="row.diff"></label></td>
										<td><label class="control-label" ng-bind="row.profitLoss"></label></td>


									</tr>

								</tbody>
							</table>



						</fieldset>
					</div>



				</div>





				<div class="table-responsive clear"
					ng-if="cnReq.revQuo!='' && cnReq.invoiceNo.indexOf('GGI')>-1">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1"></th>

								<th colspan=1 class="width_13 text-center">Account Head<span
									style="color: red;"> *</span></th>
								<th colspan=1 class="width_10 text-center">Narration<span
									style="color: red;"> *</span></th>
								<th colspan=1 class="width_10 text-center">TC Amt<span
									style="color: red;"> *</span></th>
								<th colspan=1 class=" width_10 text-center">BC
									Amt({{companyCurrency}})<span style="color: red;"> *</span>
								</th>
								<th colspan=1 class="width_1"></th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in cnReq.difftables"
							ng-controller="cnRequesttablectrl">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>

								<td>
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="crdtlAcctHeadList" property="row.acctName"
												id="acctName{{trIndex}}" object="acctName"
												ng-model="row.acctName" ng-bind="row.acctName"
												name="acctName{{trIndex}}" validation="required"
												disabled="true"
												friendly-name="{{ 'Row' + $index + '(Account Head)'}}"
												form-name="creditNoteForm"></selectivity>
										</div>
									</div>
								</td>

								<td class="width_10">
									<div class="row">
										<div class="col-xs-12"
											ng-if="userId!='E151' &&  userId!='E458' && userId!='E527'">
											<input type="text" class="form-control input-sm"
												name="narration" data-ng-model="row.narration"
												ng-bind="row.narration" disabled name="narration{{trIndex}}"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(Narration)'}}" />
										</div>

										<div class="col-xs-12"
											ng-if="userId=='E151' ||  userId=='E458' || userId=='E527'">
											<input type="text" class="form-control input-sm"
												name="narration" data-ng-model="row.narration"
												ng-bind="row.narration" name="narration{{trIndex}}"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(Narration)'}}" />
										</div>
									</div>
								</td> BTLsubslotPorts.indexOf(list[index].submitPod)>-1

								<td ng-if="cnReq.invoiceNo.indexOf('GIN')>-1">
									<div class="row" ng-if="cnReq.cnType!='P'">
										<div class="col-xs-12"
											ng-if="userId!='E151' &&  userId!='E458' && userId!='E527'">
											<input type="text" class="form-control input-sm text-right"
												name="newTcamount" data-ng-model="row.newTcamount"
												ng-keyup="bcamountCalculation(row.newTcamount,trIndex,row)"
												ng-disabled="true" name="tcAmount{{trIndex}}"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" />
										</div>
										<div class="col-xs-12"
											ng-if="userId=='E151' ||  userId=='E458' || userId=='E527'">
											<input type="text" class="form-control input-sm text-right"
												name="newTcamount" data-ng-model="row.newTcamount"
												ng-keyup="bcamountCalculation(row.newTcamount,trIndex,row)"
												name="tcAmount{{trIndex}}" ng-disabled="true"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" />
										</div>
									</div>



									<div class="row" ng-if="cnReq.cnType=='P'">
										<div class="col-xs-12"
											ng-if="userId!='E151' &&  userId!='E458' && userId!='E527'">
											<input type="text" class="form-control input-sm text-right"
												name="difftc" data-ng-model="row.difftc"
												ng-keyup="bcamountCalculation(row.difftc,trIndex,row)"
												ng-disabled="true" name="tcAmount{{trIndex}}"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" />
										</div>
										<div class="col-xs-12"
											ng-if="userId=='E151' ||  userId=='E458' || userId=='E527'">
											<input type="text" class="form-control input-sm text-right"
												name="difftc" data-ng-model="row.difftc"
												ng-keyup="bcamountCalculation(row.difftc,trIndex,row)"
												name="tcAmount{{trIndex}}" ng-disabled="true"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" />
										</div>
									</div>



								</td>








								<td ng-if="cnReq.invoiceNo.indexOf('GGI')>-1">
									<div class="row" ng-if="cnReq.cnType!='P'">
										<div class="col-xs-12"
											ng-if="userId!='E151' &&  userId!='E458' && userId!='E527'">
											<input type="text" class="form-control input-sm text-right"
												name="newTcamount" data-ng-model="row.newTcamount"
												ng-keyup="bcamountCalculation(row.newTcamount,trIndex,row)"
												ng-disabled="false" name="tcAmount{{trIndex}}"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" />
										</div>
										<div class="col-xs-12"
											ng-if="userId=='E151' ||  userId=='E458' || userId=='E527'">
											<input type="text" class="form-control input-sm text-right"
												name="newTcamount" data-ng-model="row.newTcamount"
												ng-keyup="bcamountCalculation(row.newTcamount,trIndex,row)"
												name="tcAmount{{trIndex}}" ng-disabled="false"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" />
										</div>
									</div>



									<div class="row" ng-if="cnReq.cnType=='P'">
										<div class="col-xs-12"
											ng-if="userId!='E151' &&  userId!='E458' && userId!='E527'">
											<input type="text" class="form-control input-sm text-right"
												name="difftc" data-ng-model="row.difftc"
												ng-keyup="bcamountCalculation(row.difftc,trIndex,row)"
												ng-disabled="false" name="tcAmount{{trIndex}}"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" />
										</div>
										<div class="col-xs-12"
											ng-if="userId=='E151' ||  userId=='E458' || userId=='E527'">
											<input type="text" class="form-control input-sm text-right"
												name="difftc" data-ng-model="row.difftc"
												ng-keyup="bcamountCalculation(row.difftc,trIndex,row)"
												name="tcAmount{{trIndex}}" ng-disabled="false"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" />
										</div>
									</div>



								</td>






								<td ng-if="cnReq.invoiceNo.indexOf('GGI')>-1">
									<div class="row" ng-if="cnReq.cnType!='P'">

										<div class="col-xs-12"
											ng-if=" userId=='M001' || userId=='E151' ||  userId=='E458' || userId=='E527' ">
											<input type="text" class="form-control input-sm text-right"
												data-ng-model="row.newBcamount" step="0.01"
												ng-bind="row.newBcamount" ng-disabled="false" />
										</div>
									</div>


									<div class="row" ng-if="cnReq.cnType =='P'">

										<div class="col-xs-12"
											ng-if=" userId=='M001' || userId=='E151' ||  userId=='E458' || userId=='E527'">
											<input type="text" class="form-control input-sm text-right"
												data-ng-model="row.diff" step="0.01" ng-bind="row.diff"
												ng-disabled="false" />
										</div>
									</div>

								</td>




								<td ng-if="cnReq.invoiceNo.indexOf('GIN')>-1">
									<div class="row" ng-if="cnReq.cnType!='P'">

										<div class="col-xs-12"
											ng-if=" userId=='M001' || userId=='E151' ||  userId=='E458' || userId=='E527' ">
											<input type="text" class="form-control input-sm text-right"
												data-ng-model="row.newBcamount" step="0.01"
												ng-bind="row.newBcamount" ng-disabled="true" />
										</div>
									</div>


									<div class="row" ng-if="cnReq.cnType =='P'">

										<div class="col-xs-12"
											ng-if=" userId=='M001' || userId=='E151' ||  userId=='E458' || userId=='E527'">
											<input type="text" class="form-control input-sm text-right"
												data-ng-model="row.diff" step="0.01" ng-bind="row.diff"
												ng-disabled="true" />
										</div>
									</div>

								</td>

							</tr>
						</tbody>
					</table>

					<div class="padding-right-5" id="AddOrRmvebtn">
						<button ng-click="addCredRow(creditnoteAcctData.credittables)"
							class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled=""
							type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button ng-click="removeCredRow(cnReq.credittables)"
							class="btn btn-sm btn-danger" type="button" tooltip="Delete">
							<i class="fa  fa-trash-o"></i>
						</button>
					</div>

				</div>


























				<div class="table-responsive clear"
					ng-if="cnReq.revQuo=='' && cnReq.invoiceNo.indexOf('GGI')>-1">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th colspan=1 class="width_1"></th>
								<th colspan=1 class="width_13 text-center">Account Head<span
									style="color: red;"> *</span></th>
								<th colspan=1 class="width_10 text-center">Narration<span
									style="color: red;"> *</span></th>
								<th colspan=1 class="width_10 text-center">TC Amt<span
									style="color: red;"> *</span></th>
								<th colspan=1 class=" width_10 text-center">BC
									Amt({{companyCurrency}})<span style="color: red;"> *</span>
								</th>
								<th colspan=1 class="width_1"></th>
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in cnReq.credittables"
							ng-controller="cnRequesttablectrl">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
								<td>
									<div class="row">
										<div class="col-xs-12">
											<selectivity list="crdtlAcctHeadList"
												property="row.crdtlAccountHead"
												id="accountHeadCode{{trIndex}}" object="accHead"
												ng-model="row.crdtlAccountHead"
												name="accountHeadCode{{trIndex}}" validation="required"
												disabled="true"
												friendly-name="{{ 'Row' + $index + '(Account Head)'}}"
												form-name="creditNoteForm"></selectivity>
										</div>
									</div>
								</td>

								<td class="width_10">
									<div class="row">
										<div class="col-xs-12"
											ng-if="userId!='E151' &&  userId!='E458' && userId!='E527'">
											<input type="text" class="form-control input-sm"
												name="narration" data-ng-model="row.narration" disabled
												name="narration{{trIndex}}" validation="required"
												friendly-name="{{ 'Row' + $index + '(Narration)'}}" />
										</div>

										<div class="col-xs-12"
											ng-if="userId=='E151' ||  userId=='E458' || userId=='E527'">
											<input type="text" class="form-control input-sm"
												name="narration" data-ng-model="row.narration"
												name="narration{{trIndex}}" validation="required"
												friendly-name="{{ 'Row' + $index + '(Narration)'}}" />
										</div>
									</div>
								</td>


								<td ng-if="cnReq.invoiceNo.indexOf('GGI')>-1">
									<div class="row">
										<div class="col-xs-12"
											ng-if="userId!='E151' &&  userId!='E458' && userId!='E527'">
											<input type="text" class="form-control input-sm text-right"
												name="tcamount" data-ng-model="row.tcamount"
												ng-keyup="bcamountCalculation(row.tcamount,trIndex,row)"
												ng-disabled="false" name="tcAmount{{trIndex}}"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" />
										</div>
										<div class="col-xs-12"
											ng-if="userId=='E151' ||  userId=='E458' || userId=='E527'">
											<input type="text" class="form-control input-sm text-right"
												name="tcamount" data-ng-model="row.tcamount"
												ng-keyup="bcamountCalculation(row.tcamount,trIndex,row)"
												name="tcAmount{{trIndex}}" ng-disabled="false"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" />
										</div>
									</div>
								</td>


								<td ng-if="cnReq.invoiceNo.indexOf('GIN')>-1">
									<div class="row">
										<div class="col-xs-12"
											ng-if="userId!='E151' &&  userId!='E458' && userId!='E527'">
											<input type="text" class="form-control input-sm text-right"
												name="tcamount" data-ng-model="row.tcamount"
												ng-keyup="bcamountCalculation(row.tcamount,trIndex,row)"
												ng-disabled="true" name="tcAmount{{trIndex}}"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" />
										</div>
										<div class="col-xs-12"
											ng-if="userId=='E151' ||  userId=='E458' || userId=='E527'">
											<input type="text" class="form-control input-sm text-right"
												name="tcamount" data-ng-model="row.tcamount"
												ng-keyup="bcamountCalculation(row.tcamount,trIndex,row)"
												name="tcAmount{{trIndex}}" ng-disabled="true"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
												friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" />
										</div>
									</div>
								</td>

								<td ng-if="cnReq.invoiceNo.indexOf('GIN')>-1">
									<div class="row">
										<div class="col-xs-12"
											ng-if="userId!='E151' &&  userId!='E458' && userId!='E527' ">
											<input type="text" class="form-control input-sm text-right"
												data-ng-model="row.bcamount" step="0.01"
												ng-blur="tcamountCalculation(row.bcamount,trIndex,row)"
												ng-disabled="true" name="bcamount{{trIndex}}"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" />
										</div>
										<div class="col-xs-12"
											ng-if="userId=='E151' ||  userId=='E458' || userId=='E527'">
											<input type="text" class="form-control input-sm text-right"
												data-ng-model="row.bcamount" step="0.01" ng-disabled="true"
												ng-blur="tcamountCalculation(row.bcamount,trIndex,row)"
												name="bcamount{{trIndex}}"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" />
										</div>
									</div>
								</td>




								<td ng-if="cnReq.invoiceNo.indexOf('GGI')>-1">
									<div class="row">
										<div class="col-xs-12"
											ng-if="userId!='E151' &&  userId!='E458' && userId!='E527' ">
											<input type="text" class="form-control input-sm text-right"
												data-ng-model="row.bcamount" step="0.01"
												ng-blur="tcamountCalculation(row.bcamount,trIndex,row)"
												ng-disabled="false" name="bcamount{{trIndex}}"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" />
										</div>
										<div class="col-xs-12"
											ng-if="userId=='E151' ||  userId=='E458' || userId=='E527'">
											<input type="text" class="form-control input-sm text-right"
												data-ng-model="row.bcamount" step="0.01" ng-disabled="false"
												ng-blur="tcamountCalculation(row.bcamount,trIndex,row)"
												name="bcamount{{trIndex}}"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
												friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" />
										</div>
									</div>
								</td>

							</tr>
						</tbody>
					</table>

					<div class="padding-right-5" id="AddOrRmvebtn">
						<button ng-click="addCredRow(creditnoteAcctData.credittables)"
							class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled=""
							type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button ng-click="removeCredRow(cnReq.credittables)"
							class="btn btn-sm btn-danger" type="button" tooltip="Delete">
							<i class="fa  fa-trash-o"></i>
						</button>
					</div>

				</div>

				<br>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
						
						 <!-- <button ng-model="add" class="btn btn-success" type="submit"
								id="savebutton" ng-if="enableRebill" ng-click="generateRebillMail(cnReq.invoiceNo)">
								<i class="fa fa-files-o"> </i> Generate ReBill 
							</button>  -->
						
						
							<button ng-model="add" class="btn btn-success" type="submit"
								id="savebutton" ng-if="!edit" ng-click="save(cnReq)">
								<i class="fa fa-save"></i> Submit
							</button>
							<!-- 	<button class="btn btn-primary"  ng-if="!cnReq.edit" type="button"  ng-click="reset()">
								<i class="fa fa-reply"></i>Reset
							</button> -->
							<button class="btn btn-success" ng-if="edit" type="submit"
								id="updatebutton" ng-click="update(AssetMasterForm)">
								<!-- ng-disabled="AssetMasterForm.$error.required -->
								<i class="fa fa-save"></i> Update
							</button>
							<!-- <button class="btn btn-primary"  ng-if="cnReq.edit" type="button"  ng-click="reset()">
								<i class="fa fa-reply"></i>Reset
							</button>  -->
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

	<script type="text/ng-template" id="invoiceMail">

<div class="modal-header"> Are you sure to send Email? </div>
<div class="row">
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="SendConfirm()">OK</button>
	<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>
</div>
 </script>
