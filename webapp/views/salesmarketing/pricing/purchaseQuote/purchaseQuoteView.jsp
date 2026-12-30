<style>
.borderclass {
	border: 2px solid !important;
	border-color: #aaa !important;
}
</style>

<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<div class="table-responsive ">
				<table
					class="table table-striped table-bordered table-hover dataTable no-footer"
					width="100%" role="grid">
					<thead class="dataTables-Main-Head">
						<tr class="active">
							<th colspan=1 class="borderclass">Quotation No</th>
							<th colspan=1 class="borderclass">Issue Date</th>
							<th colspan=1 class="borderclass">Vendor</th>
							<th colspan=1 class="borderclass">Currency</th>
							<th colspan=1 class="borderclass">Payment Terms</th>
							<th colspan=1 class="borderclass">Remarks</th>
							<th colspan=1 class="borderclass">MARSALINER</th>
							<th colspan=1 class="borderclass">India Port</th>
							<th colspan=1 class="borderclass">Quotation Type</th>
							<th colspan=1 class="borderclass">Container Type</th>
							<th colspan=1 class="borderclass">Vessel</th>
							<th colspan=1 class="borderclass">Voyage</th>
						</tr>

					</thead>
					<tr ng-repeat-start="objTranslationItem in lQuotationobj">

						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.quotationNo}}</span></td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.dataOfIssue}}</span></td>
						<td colspan=1 class="borderclass"><span>{{objTranslationItem.mloCode}}</span>
						</td>

						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.currency}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.paymentTerms}}{{objTranslationItem.paymentMode}}</span>
						</td>
						<td colspan=1 class="borderclass width_20"><span>{{objTranslationItem.remarks}}{{objTranslationItem.updationhistory}}</span>
						</td>
						<td colspan=1 class="borderclass width_10"><span
							ng-if="objTranslationItem.marsa">Y</span> <span
							ng-if="!objTranslationItem.marsa">N</span></td>
							
							<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.indiaPort}}</span>
						</td>

						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.quotationType}}</span>
						</td>

						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.containerType}}</span>
						</td>

						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.vessel}}</span>
						</td>
						<td colspan=1 class="borderclass"><span class="tool-tip-span">{{objTranslationItem.voyage}}</span>
						</td>

					</tr>
					<tr >
					<td colspan=2 class="borderclass">FILE ATTACHMENT</td>
						<td colspan=10 class="borderclass"><span class="tool-tip-span" ng-repeat="(tIndex, filelist) in objTranslationItem.files">
					 
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>

											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											<br>
							
						 
						</span></td>
					</tr>
					<tr
						ng-repeat-start="objTranstableItem in objTranslationItem.charges">
						<td colspan=10></td>
					</tr>
					<tr class="active ">
						<th colspan=4 class="borderclass">Created By</th>
						<th colspan=3 class="borderclass">Created Date</th>
						<th colspan=4 class="borderclass">Modified By</th>
						<th colspan=3 class="borderclass">Modified Date</th>


					</tr>
					<tr class=" ">
						<td colspan=4 class="borderclass">{{objTranslationItem.createdby}}</td>
						<td colspan=3 class="borderclass">{{objTranslationItem.createddt}}</td>
						<td colspan=4 class="borderclass">{{objTranslationItem.modifiedby}}</td>
						<td colspan=3 class="borderclass">{{objTranslationItem.modifieddt}}</td>



					</tr>

					<tr class="active"
						ng-repeat-start="objTransrowItem in objTranstableItem.chargesDetails">
						<th colspan=2 class="borderclass">SHIPMENT</th>
						<th colspan=2 class="borderclass">SERVICE</th>
						<th colspan=2 class="borderclass">CUST #</th>
						<th colspan=1 class="borderclass">POL</th>
						<th colspan=1 class="borderclass">POD</th>
						<th colspan=2 class="borderclass">VALID FROM</th>
						<th colspan=2 class="borderclass">VALID TILL</th>
					</tr>

					<tr>
						<td colspan=2 class="borderclass">{{objTransrowItem.termsofshipment}}</td>
						<td colspan=2 class="borderclass">{{objTransrowItem.sectorName}}</td>
						<td colspan=2 class="borderclass">{{objTransrowItem.customerName}}</td>
						<td colspan=1 class="borderclass">{{objTransrowItem.pol}}</td>
						<td colspan=1 class="borderclass">{{objTransrowItem.pod}}</td>


						<td colspan=2 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.validFrom}}</span>
						</td>
						<td colspan=2 class="borderclass"><span class="tool-tip-span">{{objTransrowItem.validTill}}</span>
						</td>
					</tr>


					<tr class="active">
						<th class="borderclass" colspan=6>TYPE OF CHARGES</th>
						<th class="borderclass">M20</th>
						<th class="borderclass">M40</th>
						<th class="borderclass">M45</th>
						<th class="borderclass">D20</th>
						<th class="borderclass">D40</th>
						<th class="borderclass">D45</th>

					</tr>
					<tr ng-repeat="objTranshandsonItem in objTransrowItem.handson"
						ng-show="objTranshandsonItem.M20!=0.0 || objTranshandsonItem.M40!=0.0 || objTranshandsonItem.M45!=0.0 ||
            objTranshandsonItem.D20!=0.0 || objTranshandsonItem.D40!=0.0 || objTranshandsonItem.D45!=0.0   ">
						<td class="borderclass" colspan=6><span class="tool-tip-span">{{objTranshandsonItem.Type}}</span></td>
						<td class="borderclass"><span class="tool-tip-span">{{objTranshandsonItem.M20}}</span></td>
						<td class="borderclass"><span class="tool-tip-span">{{objTranshandsonItem.M40}}</span></td>
						<td class="borderclass"><span class="tool-tip-span">{{objTranshandsonItem.M45}}</span>
						</td>
						<td class="borderclass"><span class="tool-tip-span">{{
								objTranshandsonItem.D20}}</span></td>
						<td class="borderclass"><span class="tool-tip-span">{{objTranshandsonItem.D40}}</span>
						</td>
						<td class="borderclass"><span class="tool-tip-span">{{objTranshandsonItem.D45}}</span>
						</td>



					</tr>
					<tr ng-repeat-end></tr>
					<tr ng-repeat-end></tr>
					<tr ng-repeat-end></tr>
				</table>
			</div>
		</div>
		<div class="text-center">
			<button class="btn btn-Info" ng-click="cancel()" type="button">
				Back</button>
			<button class="btn btn-success" ng-click="print()" type="button">Print</button>
			<security:authorize access="hasRole('F0221_${modify}')">
				<button class="btn btn-info" ng-click="saveAs()" type="button">Save
					As</button>
			</security:authorize>
		</div>


	</div>
</div>
