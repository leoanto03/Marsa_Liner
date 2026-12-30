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
						<tr class="active">
							<th colspan=1 class="text-center borderclass">Quotation No</th>
							<th colspan=1 class="text-center borderclass">Issue Date</th>
							<th colspan=1 class="text-center borderclass">Customer</th>
							<th colspan=1 class="text-center borderclass">Payer</th>
							<th colspan=1 class="text-center borderclass">Quotation Type</th>
							<th colspan=1 class="text-center borderclass">Remarks</th>
							<th colspan=1 class="text-center borderclass">Vessel</th>
							<th colspan=1 class="text-center borderclass">Voyage</th>
							<th colspan=1 class="text-center borderclass">TEUS</th>
							<th colspan=1 class="text-center borderclass">Copy Quot#</th>
							<th colspan=1 class="text-center borderclass">Attached Files</th>
							<th colspan=1 class="text-center borderclass">Sub Slot</th>
						</tr>
					</thead>
					<tr ng-repeat-start="objTranslationItem in lTransQuotobj">
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.quotationNo}}</span></td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.dataOfIssue}}</span>
						</td>
						<td colspan=1 class="borderclass"><span colspan=1>{{objTranslationItem.mloCode}},{{objTranslationItem.mloAddress}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.payerCode}},{{objTranslationItem.payerAddress}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.quotationType}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.remarks}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.vessel}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.voyage}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.teus}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.oldQuotation}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span"
							ng-repeat="(tIndex, filelist) in objTranslationItem.files">

								<a id="tbnewExport{{tIndex}}" style="display: none"
								href="{{filelist.filepath}}/{{filelist.filename}}"
								download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
								ng-click="downloadNewFile(tIndex)" style="color: green">{{filelist.filename}}</a>
								<br>


						</span></td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.slotname}}</span>
						</td>
					</tr>
					<tr class="active " ng-if="companydetails.text=='C0001'">
						<th colspan=2 class="borderclass">Created By</th>
						<th colspan=1 class="borderclass">Created Date</th>
						<th colspan=2 class="borderclass">Modified By</th>
						<th colspan=1 class="borderclass">Modified Date</th>
						<th colspan=1 class="borderclass">All In Rate</th>
						<th colspan=1 class="borderclass">PHC Payer</th>
						<th colspan=1 class="borderclass">Sub Slot</th>


						<th colspan=1 class="borderclass"
							ng-if="userId=='M001' || userId=='E002' || userId=='E046' || userId=='E427'">Private</th>
						<th colspan=1 class="borderclass"
							ng-if="userId!='M001' && userId!='E002' && userId!='E046' && userId!='E427'"></th>

						<th colspan=1 class="borderclass">PRMOC</th>
						<th colspan=1 class="borderclass">VERIFIED</th>
					</tr>
					<tr class="active " ng-if="companydetails.text!='C0001'">
						<th colspan=2 class="borderclass">Created By</th>
						<th colspan=1 class="borderclass">Created Date</th>
						<th colspan=2 class="borderclass">Modified By</th>
						<th colspan=1 class="borderclass">Modified Date</th>
						<th colspan=1 class="borderclass">Approved By</th>
						<th colspan=1 class="borderclass">Approved Date</th>
						<th colspan=1 class="borderclass">All In Rate</th>
						<th colspan=1 class="borderclass">PHC Payer</th>
						<th colspan=1 class="borderclass">PRMOC</th>
						<th colspan=1 class="borderclass">Container Type</th>

					</tr>

					<tr class=" " ng-if="companydetails.text=='C0001'">
						<td colspan=2 class="borderclass">{{objTranslationItem.createdby}}</td>
						<td colspan=1 class="borderclass">{{objTranslationItem.createddt}}</td>
						<td colspan=2 class="borderclass">{{objTranslationItem.modifiedby}}</td>
						<td colspan=1 class="borderclass">{{objTranslationItem.modifieddt}}</td>
						<td colspan=1 class="borderclass"><span
							ng-show="objTranslationItem.allinrate==true">Y</span> <span
							ng-show="objTranslationItem.allinrate==false">N</span></td>


						<td colspan=1 class="borderclass">
							{{objTranslationItem.phcPayer}}</td>
						<td colspan=1 class="borderclass">
							{{objTranslationItem.slotname}}</td>

						<td colspan=1 class="borderclass"
							ng-if="userId=='M001' || userId=='E002' 
							|| userId=='E046' || userId=='E427'"><span
							ng-show="objTranslationItem.isprivate==true">Y</span> <span
							ng-show="objTranslationItem.isprivate==false">N</span></td>

						<td colspan=1 class="borderclass"
							ng-if="userId!='M001' && userId!='E002' && userId!='E046' && userId!='E427'">
						</td>
						<td colspan=1 class="borderclass"><span
							ng-show="objTranslationItem.prmoc==true">Y</span> <span
							ng-show="objTranslationItem.prmoc==false">N</span></td>
						<td colspan=1 class="borderclass"><span
							ng-show="objTranslationItem.verify==true">Y</span> <span
							ng-show="objTranslationItem.verify==false">N</span></td>
					</tr>

					<tr class=" " ng-if="companydetails.text!='C0001'">
						<td colspan=2 class="borderclass">{{objTranslationItem.createdby}}</td>
						<td colspan=1 class="borderclass">{{objTranslationItem.createddt}}</td>
						<td colspan=2 class="borderclass">{{objTranslationItem.modifiedby}}</td>
						<td colspan=1 class="borderclass">{{objTranslationItem.modifieddt}}</td>
						<td colspan=1 class="borderclass">{{objTranslationItem.approvedby}}</td>
						<td colspan=1 class="borderclass">{{objTranslationItem.approveDate}}</td>

						<td colspan=1 class="borderclass"><span
							ng-show="objTranslationItem.allinrate==true">Y</span> <span
							ng-show="objTranslationItem.allinrate==false">N</span></td>


						<td colspan=1 class="borderclass">
							{{objTranslationItem.phcPayer}}</td>
						<td colspan=1 class="borderclass"><span
							ng-show="objTranslationItem.prmoc==true">Y</span> <span
							ng-show="objTranslationItem.prmoc==false">N</span></td>
						<td colspan=1 class="borderclass">
							{{objTranslationItem.containerType}}</td>

					</tr>
					<tr
						ng-repeat-start="objTranstableItem in objTranslationItem.charges">
						<td colspan=9></td>
					</tr>
					<tr class="active"
						ng-repeat-start="objTransrowItem in objTranstableItem.chargesDetails">
						<th colspan=2 class="text-center borderclass">Terms Of
							Shipment</th>
						<th colspan=2 class="text-center borderclass">POL</th>
						<th colspan="3" class="text-center borderclass">POT</th>
						<th colspan=2 class="text-center borderclass">FPOD</th>
						<th colspan=1 class="text-center borderclass">VALID FROM</th>
						<th colspan=1 class="text-center borderclass">VALID TILL</th>
						<th colspan=1 class="text-center borderclass"><span
							ng-if="companydetails.text=='C0001'"> PRICING REFERENCE<span></th>
					</tr>
					<tr>
						<td colspan=2 class="borderclass">{{objTransrowItem.termsofshipment}}</td>
						<td colspan=2 class="borderclass">{{objTransrowItem.pol}}</td>

						<td colspan=3 class="borderclass"><span
							ng-repeat="(portIndex, pot) in objTransrowItem.potList"
							class="tool-tip-span"><b>POT {{portIndex+1}} - </b>

								{{pot.pot}} <br> </span></td>
						<td colspan=2 class="borderclass">{{objTransrowItem.pod}}</td>
						<td colspan=1 class="text-center borderclass"><span
							class="tool-tip-span">{{objTransrowItem.validFrom}}</span></td>
						<td colspan=1 class="text-center borderclass"><span
							class="tool-tip-span">{{objTransrowItem.validTill}}</span></td>

						<td colspan=1 class="text-center borderclass"
							ng-if="companydetails.text=='C0001'"><span
							class="tool-tip-span">{{objTransrowItem.pricingremarks}}</span></td>
					</tr>

					<tr class="active"
						ng-repeat-start="(handsonindex,objTranshandsonItem) in objTransrowItem.handson">
						<th ng-show="handsonindex!=0" colspan=6
							class="success borderclass">TYPE OF CHARGES
							({{objTransrowItem.heading[handsonindex]}})</th>
						<th ng-show="handsonindex!=0" class="success borderclass">M20</th>
						<th ng-show="handsonindex!=0" class="success borderclass">M40</th>
						<th ng-show="handsonindex!=0" class="success borderclass">M45</th>
						<th ng-show="handsonindex!=0" class="success borderclass">D20</th>
						<th ng-show="handsonindex!=0" class="success borderclass">D40</th>
						<th ng-show="handsonindex!=0" class="success borderclass">D45</th>

						<th ng-show="handsonindex==0" colspan=6 class="danger borderclass">TYPE
							OF CHARGES ({{objTransrowItem.heading[handsonindex]}})</th>
						<th ng-show="handsonindex==0" class="danger borderclass">M20</th>
						<th ng-show="handsonindex==0" class="danger borderclass">M40</th>
						<th ng-show="handsonindex==0" class="danger borderclass">M45</th>
						<th ng-show="handsonindex==0" class="danger borderclass">D20</th>
						<th ng-show="handsonindex==0" class="danger borderclass">D40</th>
						<th ng-show="handsonindex==0" class="danger borderclass">D45</th>
					</tr>

					<tr ng-repeat="objTranshandsonItem in objTranshandsonItem"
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
					<tr ng-repeat-end></tr>
					<tr ng-repeat-end></tr>
					<tr ng-repeat-end></tr>
					<tr ng-repeat-end></tr>
				</table>
			</div>
		</div>
		<div class="text-center">
			<button class="btn btn-Info" ng-click="cancel()" type="button">Back</button>


		</div>
	</div>
</div>
