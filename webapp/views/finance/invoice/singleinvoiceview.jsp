<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<security:authentication var="user" property="principal" />
						<input type="hidden" id="userId" value="${user.userId}">
<div class="wrapper-md">
	<!-- <div class="panel panel-default panel-default-form"> -->
		<div class="panel-heading panel-heading-form font-bold">
		<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<!-- <ol class="breadcrumb inline-block padding-left-10">
				<li><a>Finance</a></li>
				<li><a>Invoice </a></li>
				<li><a x-ui-sref="">Invoice View </a></li>

			</ol> -->
		</div>

		<div class="panel panel-default">

			<div class="panel-body">
				<form class="form-horizontal" name="billAddForm" role="form">
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">

									<label class="col-md-6 control-label">Location </label> <label
										class="col-md-6 text-left control-label"
										ng-bind="viewInvoiceHeader.locationName"> </label>



								</div>


								<div class="form-group">
									<label class="col-md-6 control-label">Invoice No </label> <label
										class="col-md-6 text-left control-label"
										ng-bind="viewInvoiceHeader.invoiceno"> </label>

								</div>

								<div class="form-group" ng-if="FusrId=='E312' || FusrId=='E437' || FusrId=='E365' || FusrId=='E1226' || FusrId=='E1255' || FusrId=='E108' || FusrId=='E890' || FusrId=='E1235' || FusrId=='E1001' || FusrId=='E1187' || FusrId=='M001' 
								&& (viewInvoiceHeader.referenceNo != null && viewInvoiceHeader.referenceNo != 'null' && viewInvoiceHeader.referenceNo != '')" >
									<label class="col-md-6 control-label">Local Inv. No</label> <label
										class="col-md-6 text-left control-label"
										ng-bind="viewInvoiceHeader.referenceNo"> </label>

								</div>
								
								<div class="form-group">
									<label class="col-md-6 control-label">Vessel</label> <label
										class="col-md-6 text-left control-label"
										ng-bind="viewInvoiceHeader.vessel"> </label>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label">Voyage </label> <label
										class="col-md-6 text-left control-label"
										ng-bind="viewInvoiceHeader.voyage"> </label>
								</div>
								
						         <div class="form-group">
									<label class="col-md-6 control-label">Pol </label>  <label
										class="col-md-6 text-left control-label" 
										ng-bind="viewInvoiceHeader.pol">

								</div>

								<div class="form-group">
									<label class="col-md-6 control-label">Quot. Valid from </label>  <label
										class="col-md-6 text-left control-label" 
										ng-bind="viewInvoiceHeader.quotValidFrom">

								</div>





							</fieldset>
						</div>
						<div class="col-sm-12 col-md-4 col-lg-4">
							<fieldset>
							
							
								<div class="form-group">
									<label class="col-md-6 control-label">BL No </label> <label
										class="col-md-6 text-left control-label"
										ng-bind="viewInvoiceHeader.blno"> </label>

								</div>							

								<div class="form-group">
									<label class="col-md-6 control-label">Date </label> <label
										class="col-md-6 text-left control-label"
										ng-bind="viewInvoiceHeader.invoiceDate"> </label>

								</div>

								<div class="form-group">
									<label class="col-md-6 control-label">Quot. No </label>
									
									<!-- <a href="#/quotation/view/{{viewInvoiceHeader.quotNo}}"><label
										class="col-md-6 text-left control-label"
										ng-bind="viewInvoiceHeader.quotNo"> </label></a> -->
										<a href="#/quotation/view/{{viewInvoiceHeader.quotNo}}" target="_blank"
										 ng-bind="viewInvoiceHeader.quotNo" class="col-md-6 text-left control-label"
										ng-if="viewInvoiceHeader.quotNo.indexOf('QT') == -1" >{{viewInvoiceHeader.quotNo}}</a>
										 <a href="#/transhQuotList/view/{{viewInvoiceHeader.quotNo}}" target="_blank"
										 ng-bind="viewInvoiceHeader.quotNo" class="col-md-6 text-left control-label"
										 ng-if="viewInvoiceHeader.quotNo.indexOf('QO') == -1">{{viewInvoiceHeader.quotNo}}</a>

								</div>



								<div class="form-group">
									<label class="col-md-6 control-label">Currency</label><label
										class="col-md-6 text-left control-label"
										ng-bind="viewInvoiceHeader.currency"> </label> </label>


								</div>


								
								<div class="form-group">
									<label class="col-md-6 control-label">Pod </label>  <label
										class="col-md-6 text-left control-label" 
										ng-bind="viewInvoiceHeader.pod">

								</div>							
								
								<div class="form-group">
									<label class="col-md-6 control-label">Quot. Valid To  </label>  <label
										class="col-md-6 text-left control-label" 
										ng-bind="viewInvoiceHeader.quotValidTo">

								</div>								


							</fieldset>
						</div>
						
						
						
						<div class="col-sm-12 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<br>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label">Cust.</label><label
										class="col-md-6 text-left control-label"
										ng-bind="viewInvoiceHeader.customer"> </label> </label>


								</div>
								<div class="form-group">
									<label class="col-md-6 control-label">Payer </label>  <label
										class="col-md-6 text-left control-label" 
										ng-bind="viewInvoiceHeader.agent">

								</div>							


								<div class="form-group">
									<label class="col-md-6 control-label">Ex. Rate </label>  <label
										class="col-md-6 text-left control-label" 
										ng-bind="viewInvoiceHeader.exchangeRate">

								</div>
								
								<div class="form-group">
    <label class="col-md-6 control-label">All in Rate </label>
    <label class="col-md-6 text-left control-label">
        {{viewInvoiceHeader.allInRate == true ? 'Y' : 'N'}}
    </label>
</div>
								
							    


							</fieldset>
						</div>	
					</div>
					
					<div class="row book-widget-row">
						<div class="col-sm-12">
								<fieldset>	
									<div class="form-group">
										<label class="col-md-2 control-label">Quot. Remarks </label>  <label
											class="col-md-10 text-left control-label" 
											ng-bind="viewInvoiceHeader.remarks">
	
									</div>
								</fieldset>
						</div>	
					</div>
					<div class="table-responsive">
						<table class="table table-striped b-t b-light">
							<thead>
								<tr>

									<th colspan="2" rowspan="2" class="text-center" valign="top">Charges</th>
									<!--  <th colspan="2" ng-repeat="objCont in containersList" class="text-center">{{objCont.containerType}} </th>  -->
									<th colspan="2" class="text-center" valign="top">M20</th>
									<th colspan="2" class="text-center" valign="top">M40</th>
									<th colspan="2" class="text-center" valign="top">M45</th>

									<th colspan="2" class="text-center" valign="top">D20</th>
									<th colspan="2" class="text-center" valign="top">D40</th>
									<th colspan="2" class="text-center" valign="top">D45</th>

									<th colspan="2" class="text-center" valign="top">R20</th>
									<th colspan="2" class="text-center" valign="top">R40</th>

									<th colspan="2" class="text-center" valign="top">OOG20</th>
									<th colspan="2" class="text-center" valign="top">OOG40</th>

									<th colspan="2" class="text-center" valign="top">RI20</th>
									<th colspan="2" class="text-center" valign="top">RI40</th>
									
									<th colspan="2" class="text-center" valign="top">FLEXI 20</th>
									<th colspan="2" class="text-center" valign="top">FLEXI 40</th>
									
									
									<th colspan="2" class="text-center" valign="top">IM51 20</th>
									<th colspan="2" class="text-center" valign="top">IM51 40</th>
									
									<th colspan="2" class="text-center" valign="top">OOG SLOT LOSS</th>
									
									
									
									<!-- <th colspan="2" class="text-center" valign="top">OOG SL</th> -->

									<th rowspan="2" colspan="2" class="text-center" valign="top">MT
										Qty.</th>
									<th rowspan="2" colspan="2" class="text-center" valign="top">MT
										Amt.</th>

									<th rowspan="2" colspan="2" class="text-center" valign="top">LDN
										Qty.</th>
									<th rowspan="2" colspan="2" class="text-center" valign="top">LDN
										Amt.</th>

									<th rowspan="2" colspan="2" class="text-center" valign="top">Total
										Qty.</th>
									
									<th rowspan="2" colspan="2" class="text-center" valign="top">Lumpsum Amt</th>

									<th rowspan="2" colspan="2" class="text-center" valign="top">Total Local
										</th>
									<th rowspan="2" colspan="2" class="text-center" valign="top">Total
										USD</th>	
									
									<th rowspan="2" colspan="2" class="text-center" valign="top">Total
										AED</th>	

								</tr>
								<tr class="width_20">

									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>

									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>

									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>
									
									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>									

									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>

									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>

									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>

									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>

									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>


									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>


									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>

									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>

									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>
									
									
									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>

									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>
									
									
									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>
									
									<th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>

									<!-- <th colspan="2">
										<table style="width: 130%">
											<tr>
												<th class="width_8 text-center">Qty</th>&nbsp;
												<th class="width_8 text-center">Rate</th>
											</tr>
										</table>
									</th>	 -->																	



								</tr>
								
							</thead>
							<tbody>
								<tr ng-repeat="objItem in viewInvoiceHeaderDtl">



									<td class="sorting width_10" ng-bind="objItem.slNo"></td>
									<td class="sorting width_250" ng-bind="objItem.surName"></td>

									<td class="sorting width_15" ng-bind="objItem.m20 "></td>
									<td class="sorting width_15" ng-bind="objItem.m20rate"></td>

									<td class="sorting width_15" ng-bind="objItem.m40"></td>
									<td class="sorting width_15" ng-bind="objItem.m40rate"></td>


									<td class="sorting width_15" ng-bind="objItem.m45"></td>
									<td class="sorting width_15" ng-bind="objItem.m45rate"></td>


									<td class="sorting width_15" ng-bind="objItem.d20"></td>
									<td class="sorting width_15" ng-bind="objItem.d20rate"></td>

									<td class="sorting width_15" ng-bind="objItem.d40"></td>
									<td class="sorting width_15" ng-bind="objItem.d40rate"></td>


									<td class="sorting width_15" ng-bind="objItem.d45"></td>
									<td class="sorting width_15" ng-bind="objItem.d45rate"></td>

									<td class="sorting width_15" ng-bind="objItem.r20"></td>
									<td class="sorting width_15" ng-bind="objItem.r20rate"></td>

									<td class="sorting width_15" ng-bind="objItem.r40"></td>
									<td class="sorting width_15" ng-bind="objItem.r40rate"></td>

									<td class="sorting width_15" ng-bind="objItem.oog20"></td>
									<td class="sorting width_15" ng-bind="objItem.oog20rate"></td>


									<td class="sorting width_15" ng-bind="objItem.oog40"></td>
									<td class="sorting width_15" ng-bind="objItem.oog40rate"></td>

									<td class="sorting width_15" ng-bind="objItem.rI20"></td>
									<td class="sorting width_15" ng-bind="objItem.rI20rate"></td>

									<td class="sorting width_15" ng-bind="objItem.rI40"></td>
									<td class="sorting width_15" ng-bind="objItem.rI40rate"></td>
									
									<td class="sorting width_15" ng-bind="objItem.flexi20"></td>
									<td class="sorting width_15" ng-bind="objItem.flexi20rate"></td>
									
									<td class="sorting width_15" ng-bind="objItem.flexi40"></td>
									<td class="sorting width_15" ng-bind="objItem.flexi40rate"></td>									
									
									<td class="sorting width_15" ng-bind="objItem.im5120"></td>
									<td class="sorting width_15" ng-bind="objItem.im5120rate"></td>	
									
									<td class="sorting width_15" ng-bind="objItem.im5140"></td>
									<td class="sorting width_15" ng-bind="objItem.im5140rate"></td>	
									
									<td class="sorting width_15" ng-bind="objItem.oogSl"></td>
									<td class="sorting width_15" ng-bind="objItem.oogSlrate"></td>																									


									<td  colspan="2" class="width_1" ng-bind="objItem.mtQty"></td>
									<td  colspan="2" class="width_1" ng-bind="objItem.mtAmt | number:2"></td>
                                    
                                    <td  colspan="2" class="width_1" ng-bind="objItem.ldnQty"></td>
									<td  colspan="2" class="width_1" ng-bind="objItem.ldnAmt | number:2"></td>
									<td  colspan="2" class="width_1" ng-bind="objItem.totQty"></td>
									<td  colspan="2" class="width_1" ng-bind="objItem.lumpsum_rate | number:2"></td>
									<td  colspan="2" class="width_1" ng-bind="objItem.totalLocalAmt | number:2"></td>
									<td  colspan="2" class="width_1" ng-bind="objItem.totalAmt | number:2"></td>
									<td class="width_8" align="right" ng-bind="objItem.totalAedlAmt | number:2"></td>
									


								</tr>
							</tbody>					
	


</table>

             			<div class="padding-right-5">
						<div class="col-md-12">
						<fieldset ng-disabled="viewDisable">
							<div class="form-group">
								<label class="col-md-2 col-md-offset-6 control-label">Total</label>
								<div class="col-md-2">
									<input type="text" class="form-control input-sm"
										id="TxtTotalTcAmt" name="totalTcAmt"
										ng-model="viewInvoiceHeader.amttotal | number:2" readonly>
								</div>
								<div class="col-md-2">
									<input type="text" class="form-control input-sm"
										id="TxtTotalBcAmt" name="totalBcAmt"
										ng-model="viewInvoiceHeader.total | number:2" readonly>
								</div>
							</div>
						</fieldset>
						</div>
					</div>	


						<!-- <div class="col-md-12">
							<div class="form-group">
								<label class="col-md-7 control-label">Total</label>
								<div class="col-md-2  control-label"
									ng-bind="viewInvoiceHeader.strTotalAED"></div>
								<div class="col-md-2  control-label"
									ng-bind="viewInvoiceHeader.strTotalUSD"></div>
							</div>
						</div> -->
						
					</div>


					<div class="form-actions">
						<div class="row">
							<div class="col-md-12">
							<button class="btn btn-danger" ng-if="invoiceTable==true" ng-click="cancel1()" type="button">
									<i class="fa fa-close"></i> Cancel
								</button>
								<button class="btn btn-danger" ng-if="invoiceTable==false" ng-click="cancel()" type="button">
									<i class="fa fa-close"></i> Cancel
								</button>
								<express-sync-button invoice-no="viewInvoiceHeader.invoiceno" ng-if="invoiceTable==false"></express-sync-button>
								<button class="btn btn-success" type="button" ng-if="invoiceTable==false" ng-click="clickInvoiceFunction(viewInvoiceHeader.invoiceno,'both')">
									<i class="fa fa-print"></i> Print Both
								</button>
								<button class="btn btn-success" type="button" ng-if="invoiceTable==false" ng-click="clickInvoiceFunction(viewInvoiceHeader.invoiceno,'usd')">
									<i class="fa fa-print"></i> Print USD
								</button>
								<button class="btn btn-success" type="button" ng-if="invoiceTable==false" ng-click="clickInvoiceFunction(viewInvoiceHeader.invoiceno,'local')">
									<i class="fa fa-print"></i> Print Local
								</button>	
								<button class="btn btn-success" type="button" ng-if="invoiceTable==false && (FusrId=='E312' || FusrId=='E437' || FusrId=='E365' || FusrId=='E1226' || FusrId=='E1255' || FusrId=='E108' || FusrId=='E890' || FusrId=='E1235' || FusrId=='E1001' || FusrId=='E1187' || FusrId=='E699' || FusrId=='E865' || FusrId=='E1441' || FusrId=='E1144' || FusrId=='M001' || FusrId=='E1275' || FusrId=='E1414')" ng-click="clickInvoiceFunctionwithReference(viewInvoiceHeader.invoiceno,'both')">
									<i class="fa fa-print"></i> Print Both with Local Inv No
								</button>						        														
							</div>
						</div>
					</div>
				</form>
			</div>
		</div>
	</div>
</div>














