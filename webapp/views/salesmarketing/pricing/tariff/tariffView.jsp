<style>
.borderclass {
	border: 2px solid !important;
	border-color: #aaa !important;
}
</style>
<input type="hidden" ng-model="form_code" value="F0147">
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<div class="table-responsive ">
				<table class="table table-bordered" width="100%" role="grid">
					<thead class="dataTables-Main-Head">
						<tr class="active ">
							<th colspan=1 class="borderclass">Tariff No</th>
							<th colspan=1 class="borderclass">Issue Date</th>
<!-- 							<th colspan=2 class="borderclass" ng-if="companydetails.text=='C0001'">Customer</th> -->
<!-- 							<th colspan=1 class="borderclass" ng-if="companydetails.text!='C0001'">Customer</th> -->
<!-- 							<th colspan=1 class="borderclass">Currency</th> -->
<!-- 							<th colspan=1 class="borderclass">Quotation Type</th> -->
<!-- 							<th colspan=1 class="borderclass">Vessel</th> -->
<!-- 							<th colspan=1 class="borderclass">Voyage</th> -->
<!-- 							<th colspan=1 class="borderclass">Copy Quotation</th> -->
<!-- 							<th colspan=1 class="borderclass">Container Type</th> -->
<!-- 							<th colspan=1 class="borderclass">Container Type Billing</th> -->
<!-- 							<th colspan=1 class="borderclass">Is PCS Quote</th> -->
<!-- 							<th colspan=1 class="borderclass">Attached Files</th> -->
<!-- 							<th colspan=1 class="borderclass" ng-if="companydetails.text!='C0001'">Container Type</th> -->
						</tr>
					</thead>
					<tr ng-repeat-start="objTranslationItem in lQuotationobj">
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.quotationNo}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.dataOfIssue}}</span>
						</td>
<!-- 						<td colspan=2 class="borderclass" ng-if="companydetails.text=='C0001'"><span>{{objTranslationItem.mloCode}},</span> -->
<!-- 						<td colspan=1 class="borderclass" ng-if="companydetails.text!='C0001'"><span>{{objTranslationItem.mloCode}},</span> -->
<!-- 							<br> <span>{{objTranslationItem.address}}</span></td> -->
<!-- 						<td colspan=1 class="borderclass"><span class="tool-tip-span">USD</span> -->
<!-- 						</td> -->
<!-- 						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.quotationType}}</span> -->
<!-- 						</td> -->
<!-- 						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.vessel}}</span> -->
<!-- 						</td> -->
<!-- 						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.voyage}}</span> -->
<!-- 						</td> -->
<!-- 						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.oldQuotationNo}}</span> -->
<!-- 						</td> -->
<!-- 						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.containerType}}</span> -->
<!-- 						</td> -->
<!-- 						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.containerTypeBilling}}</span> -->
<!-- 						</td> -->
<!-- 						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.pcsInvoice}}</span> -->
<!-- 						</td> -->
<!-- 						<td colspan=1 class="borderclass"><span class="tool-tip-span" ng-repeat="(tIndex, filelist) in objTranslationItem.files"> -->
					 
<!-- 								<a id="tbnewExport{{tIndex}}" style="display: none" -->
<!-- 											href="{{filelist.filepath}}/{{filelist.filename}}" -->
<!-- 											download="{{filelist.filename}}"></a> -->

<!-- 											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a> -->
<!-- 											<br> -->
							
						 
<!-- 						</span></td> -->
<!-- 						<td colspan=1 class="borderclass" ng-if="companydetails.text!='C0001'"><span class="tool-tip-span">{{objTranslationItem.containerType}}</span> -->
<!-- 						</td> -->
					</tr>
					<tr class="active " ng-if="companydetails.text=='C0001'">
						<th colspan=2 class="borderclass">Created By</th>
						<th colspan=2 class="borderclass">Created Date</th>
						<th colspan=1 class="borderclass">Modified By</th>
						<th colspan=1 class="borderclass">Modified Date</th>
<!-- 						<th colspan=1 class="borderclass">All In Rate</th> -->
<!-- 						<th colspan=1 class="borderclass">Tender Share</th> -->
<!-- 						<th colspan=1 class="borderclass">Sub Slot</th> -->
						
<!-- 						<th colspan=1 class="borderclass" ng-if="userId=='M001' || userId=='E002' || userId=='E046' || userId=='E427'">Private</th> -->
<!-- 							<th colspan=1 class="borderclass" ng-if="userId!='M001' && userId!='E002' && userId!='E046' && userId!='E427'">PRMOC</th> -->
						
<!-- 			 <th colspan=1 class="borderclass">VERIFIED</th> -->
<!--  <th colspan=1 class="borderclass">TEUS</th> -->
					</tr>
					<tr class="active " ng-if="companydetails.text!='C0001'">
						<th colspan=2 class="borderclass">Created By</th>
						<th colspan=2 class="borderclass">Created Date</th>
						<th colspan=1 class="borderclass">Modified By</th>
						<th colspan=2 class="borderclass">Modified Date</th>
						<th colspan=1 class="borderclass">Approved By</th>
						<th colspan=1 class="borderclass">Approved Date</th>
<!-- 						<th colspan=1 class="borderclass">All In Rate</th> -->
<!-- 					<th colspan=1 class="borderclass">Tender Share</th> -->
<!-- 					<th colspan=1 class="borderclass">Sub Slot</th> -->
					</tr>

					<tr class=" " ng-if="companydetails.text=='C0001'">
						<td colspan=2 class="borderclass">{{objTranslationItem.createdby}}</td>
						<td colspan=2 class="borderclass">{{objTranslationItem.createddt}}</td>
						<td colspan=1 class="borderclass">{{objTranslationItem.modifiedby}}</td>
						<td colspan=1 class="borderclass">{{objTranslationItem.modifieddt}}</td>


<!-- 						<td colspan=1 class="borderclass"><span -->
<!-- 							ng-show="objTranslationItem.allinrate==true">Y</span> <span -->
<!-- 							ng-show="objTranslationItem.allinrate==false">N</span></td> -->
<!-- 							<td colspan=1 class="borderclass">{{objTranslationItem.tendershare}}</td> -->
<!-- 							<td colspan=1 class="borderclass">{{objTranslationItem.slotname}}</td> -->
<!-- 							<td colspan=1 class="borderclass" ng-if="userId=='M001' || userId=='E002'  -->
<!-- 							|| userId=='E046' || userId=='E427'"><span -->
<!-- 							ng-show="objTranslationItem.isprivate==true">Y</span> <span -->
<!-- 							ng-show="objTranslationItem.isprivate==false">N</span></td> -->
							
<!-- 								<td colspan=1 class="borderclass" ng-if="userId!='M001' && userId!='E002' && userId!='E046' && userId!='E427'"> -->
<!-- 								<span -->
<!-- 							ng-show="objTranslationItem.prmoc==true">Y</span> <span -->
<!-- 							ng-show="objTranslationItem.prmoc==false">N</span></td> -->
<!-- </td> -->
<!-- 	<td colspan=1 class="borderclass">	<span ng-show="objTranslationItem.verify==true">Y</span> <span -->
<!-- 							ng-show="objTranslationItem.verify==false">N</span></td> -->
<!-- <td colspan=1 class="borderclass">{{objTranslationItem.teus}}</td> -->

					</tr>

					<tr class=" " ng-if="companydetails.text!='C0001'">
						<td colspan=2 class="borderclass">{{objTranslationItem.createdby}}</td>
						<td colspan=2 class="borderclass">{{objTranslationItem.createddt}}</td>
						<td colspan=1 class="borderclass">{{objTranslationItem.modifiedby}}</td>
						<td colspan=2 class="borderclass">{{objTranslationItem.modifieddt}}</td>
						<td colspan=1 class="borderclass">{{objTranslationItem.approvedby}}</td>
						<td colspan=1 class="borderclass">{{objTranslationItem.approveDate}}</td>

<!-- 						<td colspan=1 class="borderclass"><span -->
<!-- 							ng-show="objTranslationItem.allinrate==true">Y</span> <span -->
<!-- 							ng-show="objTranslationItem.allinrate==false">N</span></td> -->
<!-- <td colspan=1 class="borderclass">{{objTranslationItem.tendershare}}</td> -->
<!-- <td colspan=1 class="borderclass">{{objTranslationItem.slotname}}</td> -->
					</tr>
					<tr
						ng-repeat-start="objTranstableItem in objTranslationItem.charges">
						<td colspan=10 class="borderclass"></td>
					</tr>
					<tr class="active"
						ng-repeat-start="objTransrowItem in objTranstableItem.chargesDetails">
<!-- 						<th colspan=1 class="borderclass">TERMS OF SHIPMENT</th> -->
<!-- 						<th colspan=2 class="borderclass">SERVICE</th> -->
						<th colspan=1 class="borderclass">FROM PORT</th>
						<th colspan=1 class="borderclass">TO PORT</th>
<!-- 						<th colspan=1 class="borderclass">PAYER</th> -->
<!-- 						<th colspan=1 class="borderclass">PAYMENT CENTER</th> -->
						<th colspan=1 class="borderclass">VALID FROM</th>
						<th colspan=1 class="borderclass">VALID TILL</th>
<!-- 						<th colspan=1 class="borderclass">PHC PAYER</th> -->
<!-- 						<th colspan=2 class="borderclass">REMARKS</th> -->


					</tr>
					<tr>
<!-- 						<td colspan=1 class="borderclass">{{objTransrowItem.termsofshipment}}</td> -->
<!-- 						<td colspan=2 class="borderclass">{{objTransrowItem.sectorName}}</td> -->
						<td colspan=1 class="borderclass">{{objTransrowItem.pol}}</td>
						<td colspan=1 class="borderclass">{{objTransrowItem.pod}}</td>
<!-- 						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.payerCode}},</span> -->
<!-- 							<br> <span>{{objTransrowItem.address}}</span></td> -->
<!-- 						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.payment}}</span> -->
<!-- 						</td> -->
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.validFrom}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.validTill}}</span>
						</td>
<!-- 						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.phcpayer}}</span> -->
<!-- 						</td> -->
<!-- 						<td colspan=2 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.remarks}}</span> -->
<!-- 						</td> -->
					</tr>
					
<!-- 						<tr> -->
						 
						
<!-- 					<td colspan=2 class="borderclass"><b>PHC PAYER:</b> -->
<!-- 							{{objTransrowItem.phcpayer}}</td> -->
<!-- 						<td colspan=1 class="borderclass"><b>THC JEA PAYER :</b> -->
<!-- 							{{objTransrowItem.thcjeapayer}}</td> -->
<!-- 						<td colspan=1 class="borderclass"><b>THC QAHMD PAYER :</b> -->
<!-- 							{{objTransrowItem.thcqahmdpayer}}</td> -->
<!-- 						<td colspan=1 class="borderclass"><b>IPA PAYER :</b> -->
<!-- 							{{objTransrowItem.ipapayer}}</td> -->
<!-- 						<td colspan=2 class="borderclass"><b>THC UQR PAYER :</b> -->
<!-- 							{{objTransrowItem.thcuqrpayer}}</td> -->
<!-- 						<td colspan=3 class="borderclass"><b>PRICING REFERENCE : </b>{{objTransrowItem.pricingremarks}} -->
<!-- 						</td> -->
<!-- 						<td colspan=2 class="borderclass"><b>MT MONITORING PAYER : </b>{{objTransrowItem.mtmonitoring}} -->
<!-- 						</td> -->

<!-- 					</tr> -->

<!-- 					<tr> -->
<!-- 						<td colspan=2 class="borderclass"><b>LUMP SUM</b></td> -->
<!-- 						<td colspan=2 class="borderclass"><b>QTY-1 :</b> -->
<!-- 							{{objTransrowItem.qty1}}</td> -->
<!-- 						<td colspan=2 class="borderclass"><b>RATE-1 :</b> -->
<!-- 							{{objTransrowItem.rate1}}</td> -->
<!-- 						<td colspan=1 class="borderclass"><b>QTY-2 :</b> -->
<!-- 							{{objTransrowItem.qty2}}</td> -->
<!-- 						<td colspan=2 class="borderclass"><b>RATE-2 :</b> -->
<!-- 							{{objTransrowItem.rate2}}</td> -->
<!-- 						<td colspan=1 class="borderclass"><b>QTY-3 :</b> -->
<!-- 							{{objTransrowItem.qty3}}</td> -->
<!-- 						<td colspan=1 class="borderclass"><b>RATE-3 :</b> -->
<!-- 							{{objTransrowItem.rate3}}</td> -->
							
<!-- 							<td colspan=1 class="borderclass" ng-if="companydetails.text!='C0001'"><b>T/S :</b> -->
<!-- 							<span class="tool-tip-span" ng-if="objTransrowItem.trans == true">Y</span> -->
<!--        <span class="tool-tip-span" ng-if="objTransrowItem.trans == false">N</span></td> -->
<!-- <td colspan=1 class="borderclass" ng-if="companydetails.text=='C0001'"></td> -->

<!-- 					</tr> -->
					<tr class="active">
						<th colspan=6 class="borderclass">TYPE OF CHARGES</th>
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
						<td class="width_20 borderclass" colspan=6><span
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


<!-- 					<tr class="" ng-if="objTransrowItem.jvQuot.length !=0" style="background-color:#9a7e83 !important">  -->
<!-- 						<th colspan=6 class="borderclass">JV TARIFF CHARGES - -->
<!-- 							{{objTransrowItem.jvQuot[0].TARIFF}}</th> -->
<!-- 						<th class="borderclass">M20</th> -->
<!-- 						<th class="borderclass">M40</th> -->
<!-- 						<th class="borderclass">M45</th> -->
<!-- 						<th class="borderclass">D20</th> -->
<!-- 						<th class="borderclass">D40</th> -->
<!-- 						<th class="borderclass">D45</th> -->
<!-- 					</tr> -->
<!-- 					<tr ng-repeat="objTranshandsonItem in objTransrowItem.jvQuot" -->
<!-- 						ng-show="objTranshandsonItem.M20!=0.0 || objTranshandsonItem.M40!=0.0 || objTranshandsonItem.M45!=0.0 || -->
<!--             objTranshandsonItem.D20!=0.0 || objTranshandsonItem.D40!=0.0 || objTranshandsonItem.D45!=0.0 " style="background-color:#d8c6c6 !important"> -->
<!-- 						<td class="width_20 borderclass" colspan=6><span -->
<!-- 							class="tool-tip-span">{{objTranshandsonItem.Type}}</span></td> -->
<!-- 						<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.M20}}</span> -->
<!-- 						</td> -->
<!-- 						<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.M40}}</span> -->
<!-- 						</td> -->
<!-- 						<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.M45}}</span> -->
<!-- 						</td> -->
<!-- 						<td class="width_6 borderclass"><span class="tool-tip-span">{{ -->
<!-- 								objTranshandsonItem.D20}}</span></td> -->
<!-- 						<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.D40}}</span> -->
<!-- 						</td> -->
<!-- 						<td class="width_6 borderclass"><span class="tool-tip-span">{{objTranshandsonItem.D45}}</span> -->
<!-- 						</td> -->
<!-- 					</tr> -->


					<tr ng-repeat-end></tr>
					<tr ng-repeat-end></tr>
					<tr ng-repeat-end></tr>
				</table>
			</div>
		</div>
		<div class="text-center">
			<button class="btn btn-Info" ng-click="cancel()" type="button">Back</button>
<!-- 			<button ng-if="userId!='E681'" class="btn btn-success" ng-click="print()" type="button">Print</button> -->
			    <security:authorize access="hasRole('F0147_${modify}')">
<!-- 			<button class="btn btn-info" ng-click="saveAs()" type="button">Save -->
<!-- 				As</button> -->
				</security:authorize>
				  <security:authorize access="hasRole('F0147_${add}')">
					<button class="btn btn-danger" ng-click="generatePurchasequot()" type="button" ng-if="lQuotationobj[0].iwspayer>0">Generate Purchase Quot </button>
					</security:authorize>
		</div>
	</div>
</div>
