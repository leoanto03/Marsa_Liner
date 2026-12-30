<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<div class="panel-body">
				<form class="form-horizontal">
					<div class="row book-widget-row">
						<div class="col-sm-12 col-md-12 col-lg-12">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label"><b>CUSTOMER:</b></label>
									<div class="col-md-8">
										<label class="col-md-12 control-label text-left">{{mloname}}</label>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
				</form>
				<div class="table-responsive "
					ng-repeat="quot in data.lMLOWiseQuotationBean">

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
         <th colspan=1 class="text-center borderclass">Copy Quot#</th>
      </tr>
     </thead>
     <tr ng-repeat-start="objTranslationItem in quot.tsquoObj" >
      <td colspan=1 class="borderclass" >
       <span class="tool-tip-span">{{objTranslationItem.quotationNo}}</span>
      </td>
      <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.dataOfIssue}}</span>
      </td>
      <td colspan=1 class="borderclass">
       <span colspan=1>{{objTranslationItem.mloCode}},{{objTranslationItem.mloAddress}}</span>
      </td>
      <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.payerCode}},{{objTranslationItem.payerAddress}}</span>
      </td>
      <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.quotationType}}</span>
      </td>
        <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.remarks}}</span>
      </td>
        <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.vessel}}</span>
      </td>
        <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.voyage}}</span>
      </td>
        <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.oldQuotation}}</span>
      </td>
      
     </tr>
            
    
      
       
     <tr ng-repeat-start="objTranstableItem in objTranslationItem.charges">
      <td colspan=7></td>
     </tr>
     <tr class="active" ng-repeat-start="objTransrowItem in objTranstableItem.chargesDetails">
      <th colspan=2 class="text-center borderclass">Terms Of Shipment</th>
      <th colspan=1 class="text-center borderclass">POL</th>
      <th colspan="3" class="text-center borderclass">POT</th>
      <th colspan=1 class="text-center borderclass">FPOD</th>
      <th colspan=1 class="text-center borderclass">VALID FROM</th>
      <th colspan=1 class="text-center borderclass">VALID TILL</th>
     </tr>
     <tr>
      <td colspan=2 class="borderclass">{{objTransrowItem.termsofshipment}}</td>
      <td colspan=1 class="borderclass">{{objTransrowItem.pol}}</td>
   
      <td colspan=3 class="borderclass">
       <span ng-repeat="(portIndex, pot) in objTransrowItem.potList" class="tool-tip-span"><b>POT {{portIndex+1}} - </b>
       
        {{pot.pot}}       <br>
        
       
      </span>
      </td>
         <td colspan=1 class="borderclass">{{objTransrowItem.pod}}</td>
      <td colspan=1 class="text-center borderclass">
       <span class="tool-tip-span">{{objTransrowItem.validFrom}}</span>
      </td>
      <td colspan=1 class="text-center borderclass" >
       <span class="tool-tip-span">{{objTransrowItem.validTill}}</span>
      </td>
     </tr>
     
     <tr class="active" ng-repeat-start="(handsonindex,objTranshandsonItem) in objTransrowItem.handson">
     <th ng-show="handsonindex!=0" colspan=3 class="success borderclass">TYPE OF CHARGES  ({{objTransrowItem.heading[handsonindex]}})</th>
      <th ng-show="handsonindex!=0" class="success borderclass">M20</th>
      <th ng-show="handsonindex!=0" class="success borderclass">M40</th>
      <th ng-show="handsonindex!=0" class="success borderclass">M45</th>
      <th ng-show="handsonindex!=0" class="success borderclass">D20</th>
      <th ng-show="handsonindex!=0" class="success borderclass">D40</th>
      <th ng-show="handsonindex!=0" class="success borderclass">D45</th>
      
       <th ng-show="handsonindex==0" colspan=3 class="danger borderclass">TYPE OF CHARGES  ({{objTransrowItem.heading[handsonindex]}})</th>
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
      <td class="width_20 borderclass" colspan=3>
       <span class="tool-tip-span">{{objTranshandsonItem.Type}}</span>
      </td>
      <td class="width_6 borderclass">
       <span class="tool-tip-span">{{objTranshandsonItem.M20}}</span>
      </td>
      <td class="width_6 borderclass">
       <span class="tool-tip-span">{{objTranshandsonItem.M40}}</span>
      </td>
      <td class="width_6 borderclass">
       <span class="tool-tip-span">{{objTranshandsonItem.M45}}</span>
      </td>
      <td class="width_6 borderclass">
       <span class="tool-tip-span">{{ objTranshandsonItem.D20}}</span>
      </td>
      <td class="width_6 borderclass">
       <span class="tool-tip-span">{{objTranshandsonItem.D40}}</span>
      </td>
      <td class="width_6 borderclass">
       <span class="tool-tip-span">{{objTranshandsonItem.D45}}</span>
      </td>
     </tr>
       <tr ng-repeat-end></tr>
     <tr ng-repeat-end></tr>
     <tr ng-repeat-end></tr>
     <tr ng-repeat-end></tr>
    </table>
				</div>
				<div class="text-center" ng-show="totalrecords==0">
					<form class="form-horizontal">
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-12 col-lg-12">
								<fieldset>
									<div class="form-group">
										<h4>
											<label class="col-md-12 control-label text-center">
												No Record Found</label>
										</h4>

									</div>
								</fieldset>
							</div>
						</div>
					</form>

				</div>
			</div>
			<div class="text-center">
				<button class="btn btn-Info" ng-click="cancel()" type="button">
					Close</button>
			</div>


		</div>
	</div>