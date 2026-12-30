
<input type="hidden" ng-model="form_code" value="F0224">
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Sales & Marketing</a></li>
				<li><a x-ui-sref="app.salesmarketing.pricing.transquotation">Pricing</a>
				</li>
				<li><a x-ui-sref="app.salesmarketing.pricing.transquotation">Customer
						Rate Request</a></li>
				<li><a>View</a></li>
			</ol>
		</div>


		<div class="panel-body">
			<div class="table-responsive ">
				<table class="table table-bordered" width="100%" role="grid">
					<thead class="dataTables-Main-Head">
						<tr class="active ">
							<th colspan=2 class="borderclass">Request No</th>
							<th colspan=2 class="borderclass">Issue Date</th>
							<th colspan=4 class="borderclass">Customer</th>
							<th colspan=1 class="borderclass">Currency</th>
							<th colspan=1 class="borderclass">Quotation Type</th>
							<th colspan=1 class="borderclass">Vessel</th>
							<th colspan=1 class="borderclass">Voyage</th>
							<th colspan=1 class="borderclass">Tender Share</th>
							<th colspan=1 class="borderclass">TEUS</th>
							<th colspan=1 class="borderclass">Sub Slot</th>
						</tr>
					</thead>
					<tr ng-repeat-start="objTranslationItem in lQuotationobj">
						<td colspan=2 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.quotationNo}}</span>
						</td>
						<td colspan=2 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.dataOfIssue}}</span>
						</td>
						<td colspan=4 class="borderclass"><span>{{objTranslationItem.mloName}},</span>
							<br> <span>{{objTranslationItem.address}}</span></td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.currencyCode}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.quotationType}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.vessel}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.voyage}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.tendershare}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.teus}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.slotname}}</span>
						</td>
					</tr>
					<tr class="active ">
						<th colspan=3 class="borderclass">Created By</th>
						<th colspan=2 class="borderclass">Created Date</th>
						<th colspan=1 class="borderclass">WO No.</th>
						<th colspan=1 class="borderclass">Customer Approved Date</th>
						<th colspan=3 class="borderclass">Modified By</th>
						<th colspan=2 class="borderclass">Modified Date</th>
						<th colspan=2 class="borderclass">Container Type</th>
						<th colspan=2 class="borderclass">Container Type Billing</th>

					</tr>

					<tr class=" ">
						<td colspan=3 class="borderclass">{{objTranslationItem.createdby}}</td>
						<td colspan=2 class="borderclass">{{objTranslationItem.createddt}}</td>
						<td colspan=1 class="borderclass">{{objTranslationItem.woNo}}</td>
						<td colspan=1 class="borderclass">{{objTranslationItem.customerapprovedate}}</td>
						<td colspan=3 class="borderclass">{{objTranslationItem.modifiedby}}</td>
						<td colspan=2 class="borderclass">{{objTranslationItem.modifieddt}}</td>
						<td colspan=2 class="borderclass">{{objTranslationItem.containerType}}</td>
						<td colspan=2 class="borderclass">{{objTranslationItem.containerTypeBilling}}</td>

					</tr>
					<tr ng-if="isCustomer">
						<td colspan=15 class="borderclass">

							<div class="row book-widget-row">
								<div class="col-sm-12 col-md-6 col-lg-6">

									<div class="form-group">
										<label class="col-md-3 control-label">File Upload </label>
										<div class="col-md-7">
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
									</div>
								</div>
								<div class="col-sm-12 col-md-6 col-lg-6">
									<div class="" ng-repeat="(tIndex, filelist) in quotation.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
										<div ng-if="filelist.quotation!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
												style="color: green">{{filelist.filename}}</a>
										</div>

										<div ng-if="filelist.quotation==''">
											{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(filelist.filename)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash"></i>
											</button>
										</div>

									</div>
									<div class=""
										ng-repeat="(tIndex, filelist) in objTranslationItem.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
										<div ng-if="filelist.quotation!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
												style="color: green">{{filelist.filename}}</a>
										</div>

										<div ng-if="filelist.quotation==''">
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
						</td>

					</tr>
					<tr ng-if="!isCustomer">
						<td colspan=2 class="borderclass"><b> Attached Files</b></td>
						<td colspan=15 class="borderclass"><span
							class="tool-tip-span"
							ng-repeat="(tIndex, filelist) in objTranslationItem.files">

								<a id="tbnewExport{{tIndex}}" style="display: none"
								href="{{filelist.filepath}}/{{filelist.filename}}"
								download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
								ng-click="downloadNewFile(tIndex)" style="color: green">{{filelist.filename}}</a>
								<br>


						</span></td>
					</tr>

					<tr
						ng-repeat-start="objTranstableItem in objTranslationItem.charges">
						<td colspan=15 class="borderclass"></td>
					</tr>
					<tr class="active"
						ng-repeat-start="objTransrowItem in objTranstableItem.chargesDetails">
						<th colspan=1 class="borderclass">TERMS OF SHIPMENT</th>
						<th colspan=1 class="borderclass">SERVICE</th>
						<th colspan=1 class="borderclass">FROM PORT</th>
						<th colspan=1 class="borderclass">TO PORT</th>
					<!-- 	<th colspan=1 class="borderclass">PAYER</th> -->
						<th colspan=1 class="borderclass">VALID FROM</th>
						<th colspan=1 class="borderclass">VALID TILL</th>
						<th colspan=1 class="borderclass">PHC PAYER</th>
						<th colspan=1 class="borderclass">THC QAHMD Payer</th>
						<th colspan=1 class="borderclass">THC JEA Payer</th>
						<th colspan=1 class="borderclass">THC UQR Payer</th>
						<th colspan=1 class="borderclass">REMARKS</th>
						<th colspan=1 class="borderclass">T/S</th>
						<th colspan=1 class="borderclass">QUOT#</th>
						<th colspan=2 class="borderclass">ACTION</th>


					</tr>
					<tr>
						<td colspan=1 class="borderclass">{{objTransrowItem.termsofshipment}}</td>
						<td colspan=1 class="borderclass">{{objTransrowItem.sectorName}}</td>
						<td colspan=1 class="borderclass">{{objTransrowItem.pol}}</td>
						<td colspan=1 class="borderclass">{{objTransrowItem.pod}}</td>
						<!-- <td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.payerName}},</span>
							<br> <span>{{objTransrowItem.address}}</span></td> -->
						<!--   <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTransrowItem.payment}}</span>
      </td>  -->
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.validFrom}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.validTill}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.phcpayerName}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.thcqahmdpayerName}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.thcjeapayerName}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.thcuqrpayerName}}</span>
						</td>
						<td colspan=1 class="borderclass"
							ng-if="!isCustomer || companyCode!='C0001'"><span
							class="tool-tip-span">{{objTransrowItem.remarks}}</span></td>
						<td colspan=1 class="borderclass"
							ng-if="isCustomer && companyCode=='C0001'"><input
							type="text" ng-model="objTransrowItem.remarks"
							class="form-control"></td>

						<td colspan=1 class="borderclass"><span class="tool-tip-span"
							ng-if="objTransrowItem.trans == true">Y</span> <span
							class="tool-tip-span" ng-if="objTransrowItem.trans == false">N</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.createNewQuot}}</span>
						</td>
						<td colspan=2 class="borderclass"
							ng-if="isCustomer &&  objTransrowItem.reqStatus.toUpperCase()=='WAITING'">
							<a class="btn" href="#" id="rowaccept"> <span
								data-toggle="tooltip" title="Approve" class="text-right"
								style="margin-left: 10px;"> <i
									class="fa fa-check fa-2x text-success"
									data-ng-click="custPortPairResponse(objTransrowItem,'A')"></i>
							</span></a> <a class="btn" href="#" id="rowreject"> <span
								data-toggle="tooltip" title="Reject" class="text-right"
								style="margin-left: 10px;"> <i
									class="fa fa-close  fa-2x text-danger"
									data-ng-click="custPortPairResponse(objTransrowItem,'R')"></i>
							</span>
						</a>


						</td>
						<td colspan=1 class="borderclass"
							ng-if="isCustomer &&  objTransrowItem.reqStatus.toUpperCase()!='WAITING'">
							{{objTransrowItem.reqStatus}}</td>
						<td colspan=1 class="borderclass" ng-if="!isCustomer">
							{{objTransrowItem.reqStatus}}</td>


					</tr>
					<tr>
						<td colspan=2 class="borderclass"><b>IPA PAYER</b></td>
						<td colspan=13 class="borderclass"> 
							{{objTransrowItem.ipapayer}}</td>
					</tr>	
					
					<tr class="active" ng-if="companyCode=='C0001'">
						<td colspan=2><b>PRICING REFERENCE</b></td>
						<td colspan=13>{{objTransrowItem.pricingremarks}}</td>
					</tr>
					
				
				<tr>
						<td colspan=2 class="borderclass"><b>LUMP SUM</b></td>
						<td colspan=2 class="borderclass"><b>QTY-1 :</b>
							{{objTransrowItem.qty1}}</td>
						<td colspan=2 class="borderclass"><b>RATE-1 :</b>
							{{objTransrowItem.rate1}}</td>
						<td colspan=2 class="borderclass"><b>QTY-2 :</b>
							{{objTransrowItem.qty2}}</td>
						<td colspan=2 class="borderclass"><b>RATE-2 :</b>
							{{objTransrowItem.rate2}}</td>
						<td colspan=2 class="borderclass"><b>QTY-3 :</b>
							{{objTransrowItem.qty3}}</td>
						<td colspan=2 class="borderclass"><b>RATE-3 :</b>
							{{objTransrowItem.rate3}}</td>
							
							<!-- <td colspan=1 class="borderclass" ng-if="companydetails.text!='C0001'"><b>T/S :</b>
							<span class="tool-tip-span" ng-if="objTransrowItem.trans == true">Y</span>
       <span class="tool-tip-span" ng-if="objTransrowItem.trans == false">N</span></td> -->
<td colspan=1 class="borderclass" ng-if="companydetails.text=='C0001'"></td>

					</tr>
					
					<tr class="active">
						<th colspan=9 class="borderclass">TYPE OF CHARGES</th>
						<th class="borderclass">M20</th>
						<th class="borderclass">M40</th>
						<th class="borderclass">M45</th>
						<th class="borderclass">D20</th>
						<th class="borderclass">D40</th>
						<th class="borderclass">D45</th>
					</tr>
					<tr ng-repeat="objTranshandsonItem in objTransrowItem.handson"
						ng-show="objTranshandsonItem.M20!=0.0 || objTranshandsonItem.M40!=0.0 || objTranshandsonItem.M45!=0.0 ||
            objTranshandsonItem.D20!=0.0 || objTranshandsonItem.D40!=0.0 || objTranshandsonItem.D45!=0.0 ">
						<td class="width_20 borderclass" colspan=9><span
							class="tool-tip-span">{{objTranshandsonItem.Type}}</span></td>
						<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.M20}}</span>
						</td>
						<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.M40}}</span>
						</td>
						<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.M45}}</span>
						</td>
						<td class="width_6 borderclass"><span class="tool-tip-span">{{
								objTranshandsonItem.D20}}</span></td>
						<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.D40}}</span>
						</td>
						<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.D45}}</span>
						</td>
					</tr>






					<tr ng-repeat-end></tr>
					<tr ng-repeat-end></tr>
					<tr ng-repeat-end></tr>
				</table>
			</div>
		</div>
		<!-- <div class="text-center">
			<button class="btn btn-Info" ng-click="cancel()" type="button">
				Close</button>
		</div> -->

		<div class="row">
			<div class="col-sm-12 col-md-12 col-lg-12">
				<div class="content">
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12">
								<button class="btn btn-success" type="button" ng-if="isCustomer"
									ng-click="custResponse('A')" id="acceptbutton">
									<i class="fa fa-check"></i> Accept
								</button>
								<button class="btn btn-warning" type="button" ng-if="isCustomer"
									ng-click="custResponse('R')" id="rejectbutton">
									<i class="fa fa-close"></i> Reject
								</button>
								<button class="btn btn-danger" type="button" ng-click="cancel()">
									<i class="fa fa-arrow-left"></i> Back
								</button>
								<security:authorize access="hasRole('F0224_${modify}')">
									<button class="btn btn-info" ng-click="saveAs()" type="button"
										ng-if="!isCustomer && userDetails.userId!='M012'">Save As</button>
								</security:authorize>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>


	</div>
</div>
