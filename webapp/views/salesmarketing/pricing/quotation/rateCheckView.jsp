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
							<th colspan=1 class="borderclass">Quotation No</th>
							<th colspan=1 class="borderclass">Issue Date</th>
							<th colspan=1 class="borderclass" ng-if="companydetails.text=='C0001'">Customer</th>
							<th colspan=1 class="borderclass" ng-if="companydetails.text!='C0001'">Customer</th>
							<th colspan=1 class="borderclass">Currency</th>
							<th colspan=1 class="borderclass">Quotation Type</th>
							<th colspan=1 class="borderclass">Vessel</th>
							<th colspan=1 class="borderclass">Voyage</th>
							<th colspan=1 class="borderclass">Copy Quotation</th>
							 
							<th colspan=1 class="borderclass"  >Container Type</th>
							<th colspan=1 class="borderclass"  >Sub Slot</th>
						</tr>
					</thead>
					<tr ng-repeat-start="objTranslationItem in lQuotationobj">
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.quotationNo}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.dataOfIssue}}</span>
						</td>
						<td colspan=1 class="borderclass" ng-if="companydetails.text=='C0001'"><span>{{objTranslationItem.mloCode}},</span>
						<td colspan=1 class="borderclass" ng-if="companydetails.text!='C0001'"><span>{{objTranslationItem.mloCode}},</span>
							<br> <span>{{objTranslationItem.address}}</span></td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">USD</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.quotationType}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.vessel}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.voyage}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.oldQuotationNo}}</span>
						</td>
					 
						<td colspan=1 class="borderclass"  ><span class="tool-tip-span">{{objTranslationItem.containerType}}</span>
						</td>
						<td colspan=1 class="borderclass"  ><span class="tool-tip-span">{{objTranslationItem.slotname}}</span>
						</td>
					</tr>
			 
					 
 
					<tr
						ng-repeat-start="objTranstableItem in objTranslationItem.charges">
						<td colspan=10 class="borderclass"></td>
					</tr>
					<tr class="active"
						ng-repeat-start="objTransrowItem in objTranstableItem.chargesDetails">
						<th colspan=1 class="borderclass">TERMS OF SHIPMENT</th>
						<th colspan=1 class="borderclass">SERVICE</th>
						<th colspan=1 class="borderclass">FROM PORT</th>
						<th colspan=1 class="borderclass">TO PORT</th>
						<th colspan=1 class="borderclass">PAYER</th>
					    <!-- <th colspan=1 class="borderclass">PAYMENT CENTER</th> --> 
						<th colspan=1 class="borderclass">PAYER LOCATION</th>
						<th colspan=1 class="borderclass">VALID FROM</th>
						<th colspan=1 class="borderclass">VALID TILL</th>
						<th colspan=1 class="borderclass">PHC PAYER</th>
						<th colspan=1 class="borderclass">REMARKS</th>


					</tr>
					<tr>
						<td colspan=1 class="borderclass">{{objTransrowItem.termsofshipment}}</td>
						<td colspan=1 class="borderclass">{{objTransrowItem.sectorName}}</td>
						<td colspan=1 class="borderclass">{{objTransrowItem.pol}}</td>
						<td colspan=1 class="borderclass">{{objTransrowItem.pod}}</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.payerCode}},</span>
							<br> <span>{{objTransrowItem.address}}</span></td>
						 <!-- <td colspan=1 class="borderclass" ng-if="objTransrowItem.location == '' || objTransrowItem.location == null"><span class="tool-tip-span">{{objTransrowItem.payment}}</span>
						</td>  -->
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.location}}</span>   <!-- ng-if="objTransrowItem.location != null && objTransrowItem.location != ''" -->
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.validFrom}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.validTill}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.phcpayer}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.remarks}}</span>
						</td>
					</tr>
					
					<tr class="active"  ng-if="companydetails.text=='C0001' && (companydetails.id=='E276' || companydetails.id=='E461' || companydetails.id=='E792' || companydetails.id=='E640' || companydetails.id=='E1447' || companydetails.id=='E557' || companydetails.id=='M001') && companydetails.companycode=='PRICING'"><td><b>PRICING REFERENCE</b></td><td> {{objTransrowItem.pricingremarks}} </td> </tr>

					<tr>
						<td colspan=1 class="borderclass"><b>LUMP SUM</b></td>
						<td colspan=1 class="borderclass"><b>QTY-1 :</b>
							{{objTransrowItem.qty1}}</td>
						<td colspan=2 class="borderclass"><b>RATE-1 :</b>
							{{objTransrowItem.rate1}}</td>
						<td colspan=1 class="borderclass"><b>QTY-2 :</b>
							{{objTransrowItem.qty2}}</td>
						<td colspan=2 class="borderclass"><b>RATE-2 :</b>
							{{objTransrowItem.rate2}}</td>
						<td colspan=1 class="borderclass"><b>QTY-3 :</b>
							{{objTransrowItem.qty3}}</td>
						<td colspan=1 class="borderclass"><b>RATE-3 :</b>
							{{objTransrowItem.rate3}}</td>
							
							<td colspan=1 class="borderclass" ng-if="companydetails.text!='C0001'"><b>T/S :</b>
							<span class="tool-tip-span" ng-if="objTransrowItem.trans == true">Y</span>
       <span class="tool-tip-span" ng-if="objTransrowItem.trans == false">N</span></td>
<td colspan=1 class="borderclass" ng-if="companydetails.text=='C0001'"></td>

					</tr>
					<tr class="active">
						<th colspan=4 class="borderclass">TYPE OF CHARGES</th>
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
						<td class="width_20 borderclass" colspan=4><span
							class="tool-tip-span">{{objTranshandsonItem.Type}}</span></td>
						<td class="width_6 borderclass" ng-if="objTranshandsonItem.M20!=0">   <span data-toggle="tooltip" title="Approve" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-check fa-2x text-success"  ></i>
        </span></span>
						</td>
						<td class="width_6 borderclass" ng-if="objTranshandsonItem.M20==0"> 
						  <span data-toggle="tooltip" title="Approve" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-close  fa-2x text-danger"  ></i>
        </span></span>
						</td>
					
					<td class="width_6 borderclass" ng-if="objTranshandsonItem.M40!=0">   <span data-toggle="tooltip" title="Approve" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-check fa-2x text-success"  ></i>
        </span></span>
						</td>
						<td class="width_6 borderclass" ng-if="objTranshandsonItem.M40==0"> 
						  <span data-toggle="tooltip" title="Approve" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-close  fa-2x text-danger"  ></i>
        </span></span>
						</td>
							<td class="width_6 borderclass" ng-if="objTranshandsonItem.M45!=0">   <span data-toggle="tooltip" title="Approve" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-check fa-2x text-success"  ></i>
        </span></span>
						</td>
						<td class="width_6 borderclass" ng-if="objTranshandsonItem.M45==0"> 
						  <span data-toggle="tooltip" title="Approve" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-close  fa-2x text-danger"  ></i>
        </span></span>
						</td>
						<td class="width_6 borderclass" ng-if="objTranshandsonItem.D20!=0">   <span data-toggle="tooltip" title="Approve" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-check fa-2x text-success"  ></i>
        </span></span>
						</td>
						<td class="width_6 borderclass" ng-if="objTranshandsonItem.D20==0"> 
						  <span data-toggle="tooltip" title="Approve" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-close  fa-2x text-danger"  ></i>
        </span></span>
						</td>
						<td class="width_6 borderclass" ng-if="objTranshandsonItem.D40!=0">   <span data-toggle="tooltip" title="Approve" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-check fa-2x text-success"  ></i>
        </span></span>
						</td>
						<td class="width_6 borderclass" ng-if="objTranshandsonItem.D40==0"> 
						  <span data-toggle="tooltip" title="Approve" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-close  fa-2x text-danger"  ></i>
        </span></span>
						</td>
						
							</td>
						<td class="width_6 borderclass" ng-if="objTranshandsonItem.D45!=0">   <span data-toggle="tooltip" title="Approve" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-check fa-2x text-success"  ></i>
        </span></span>
						</td>
						<td class="width_6 borderclass" ng-if="objTranshandsonItem.D45==0"> 
						  <span data-toggle="tooltip" title="Approve" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-close  fa-2x text-danger"  ></i>
        </span></span>
						</td>
					 
					</tr>

			 

					<tr ng-repeat-end></tr>
					<tr ng-repeat-end></tr>
					<tr ng-repeat-end></tr>
				</table>
			</div>
		</div>
		<div class="text-center">
		<a href="#/checkrate/list">	<button class="btn btn-Info"   type="button">Back</button></a>
			 
		</div>
	</div>
</div>
