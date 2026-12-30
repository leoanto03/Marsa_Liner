<style>
.borderclass{
    border: 2px solid !important;
    border-color: #aaa !important;
}
 <style>
 .ngdialog-overlay{
 
 }
.ngdialog.ngdialog-theme-plain .ngdialog-content {
	    max-width: 100%;
    width: 100%;
    position: absolute;
    top: 2%;
    left: 0%;
    margin: 0 auto;
}
</style>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
   <div class="panel-body">
   <div class="table-responsive ">
    <table class="table table-bordered" width="100%" role="grid">
     <thead class="dataTables-Main-Head">
      <tr class="active ">
       <th colspan=2 class="borderclass">Quotation No</th>
       <th colspan=1  class="borderclass">Issue Date</th>
       <th colspan=2 class="borderclass">Customer</th>
       <th colspan=1 class="borderclass">Currency</th>
       <th colspan=1 class="borderclass">Quotation Type</th> 
         <th colspan=1 class="borderclass">Vessel</th>
          <th colspan=1 class="borderclass">Voyage</th> 
      </tr>
     </thead>
     <tr ng-repeat-start="objTranslationItem in lQuotationobj">
      <td colspan=2 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.quotationNo}}</span>
      </td>
      <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.dataOfIssue}}</span>
      </td>
      <td colspan=2 class="borderclass">
       <span>{{objTranslationItem.mloCode}},</span>
       <br>
       <span>{{objTranslationItem.address}}</span>
      </td>
      <td colspan=1 class="borderclass">
       <span class="tool-tip-span">USD</span>
      </td>
        <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.quotationType}}</span>
      </td>
         <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.vessel}}</span>
      </td>
        <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTranslationItem.voyage}}</span>
      </td>
      
     </tr>
     <tr ng-repeat-start="objTranstableItem in objTranslationItem.charges">
      <td colspan=10  class="borderclass"></td>
     </tr>
     <tr class="active" ng-repeat-start="objTransrowItem in objTranstableItem.chargesDetails">
       <th colspan=1  class="borderclass">TERMS OF SHIPMENT</th>
      <th colspan=1  class="borderclass">SERVICE</th>
      <th colspan=1  class="borderclass">FROM PORT</th>
      <th colspan=1 class="borderclass">TO PORT</th>
      <th colspan=1  class="borderclass">PAYER</th>
       <th colspan=1 class="borderclass">PAYMENT CENTER</th>
      <th colspan=1 class="borderclass">VALID FROM</th>
      <th colspan=1 class="borderclass">VALID TILL</th>
        
      
      <th colspan=1 class="borderclass">REMARKS</th>
      
      
     </tr>
     <tr>
       <td colspan=1 class="borderclass">{{objTransrowItem.termsofshipment}}</td>
      <td colspan=1 class="borderclass">{{objTransrowItem.sectorName}}</td>
      <td colspan=1 class="borderclass">{{objTransrowItem.pol}}</td>
      <td colspan=1 class="borderclass">{{objTransrowItem.pod}}</td>
      <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTransrowItem.payerCode}},</span>
       <br>
       <span>{{objTransrowItem.address}}</span>
      </td>
       <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTransrowItem.payment}}</span>
      </td> 
      <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTransrowItem.validFrom}}</span>
      </td>
      <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTransrowItem.validTill}}</span>
      </td>
      <td colspan=1 class="borderclass">
       <span class="tool-tip-span">{{objTransrowItem.remarks}}</span>
      </td>
     </tr>
     <tr class="active">
      <th colspan=3  class="borderclass">TYPE OF CHARGES</th>
      <th  class="borderclass">M20</th>
      <th  class="borderclass">M40</th>
      <th class="borderclass">M45</th>
      <th class="borderclass">D20</th>
      <th class="borderclass">D40</th>
      <th class="borderclass">D45</th>
     </tr>
     <tr ng-repeat="objTranshandsonItem in objTransrowItem.handson"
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
     
     
      <tr class="active" ng-if="objTransrowItem.jvQuot.length !=0">
      <th colspan=2 class="borderclass">JV TARIFF CHARGES  - {{objTransrowItem.jvQuot[0].TARIFF}}</th>
      <th class="borderclass">M20</th>
      <th class="borderclass">M40</th>
      <th class="borderclass">M45</th>
      <th class="borderclass">D20</th>
      <th class="borderclass">D40</th>
      <th class="borderclass">D45</th>
     </tr>
     <tr ng-repeat="objTranshandsonItem in objTransrowItem.jvQuot"
      ng-show="objTranshandsonItem.M20!=0.0 || objTranshandsonItem.M40!=0.0 || objTranshandsonItem.M45!=0.0 ||
            objTranshandsonItem.D20!=0.0 || objTranshandsonItem.D40!=0.0 || objTranshandsonItem.D45!=0.0 ">
      <td class="width_20 borderclass" colspan=2>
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
    </table>
   </div>
  </div>
  <div class="text-center">
   <button class="btn btn-danger" ng-click="close()" type="button">Close</button>
  </div>
 </div>
</div>
