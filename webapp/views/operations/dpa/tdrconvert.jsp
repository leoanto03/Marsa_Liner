<style>
/* .table {
	height: 400px;
} */

#sticky{
 position: sticky;
    top: 0px;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Operation</a>
    </li>
    <li>
     <a x-ui-sref="app.salesmarketing.pricing.transquotation">DPA</a>
    </li>
    <li>
     <a x-ui-sref="app.salesmarketing.pricing.transquotation">TDR Operation</a>
    </li>
   </ol>
  </div>
  <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" name="tdrcovertForm" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-3 col-lg-3">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">
         VESSEL
         <span style="color: red">*</span>
        </label>
        <div class="col-md-7">
         <selectivity list="vesselList" property="portmsg.vessel" id="vessel_id" name="vessel_id" ng-model="portmsg.vessel" validation="required" friendly-name="VESSEL"
          form-name="tdrcovertForm"></selectivity>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-3 col-lg-3">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">
         VOYAGE
         <span style="color: red">*</span>
        </label>
        <div class="col-md-7">
         <selectivity list="voyageList" property="portmsg.voyage" id="voyage_id" name="voyage_id" ng-model="portmsg.voyage" validation="required" friendly-name="VOYAGE"
          form-name="tdrcovertForm"></selectivity>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-3 col-lg-3">
      <div class="form-group">
       <label class="col-md-5 control-label">
        POL
        <span style="color: red">*</span>
       </label>
       <div class="col-md-7">
        <selectivity list="portList" property="portmsg.pol" id="pol_id" name="pol_id" ng-model="portmsg.pol" validation="required" friendly-name="POL"
         form-name="tdrcovertForm"></selectivity>
       </div>
      </div>
     </div>
     <div class="col-sm-12 col-md-3 col-lg-3">
      <div class="form-group">
       <label class="col-md-5 control-label">POD</label>
       <div class="col-md-7">
        <selectivity list="portList" property="portmsg.pod" id="pod_id" name="pod_id" ng-model="portmsg.pod" friendly-name="POD" form-name="tdrcovertForm"></selectivity>
       </div>
      </div>
     </div>
    </div>
    <br>
    <div class="">
     <div class="row text-center">
      <div class="col-md-12 ">
       <button class="btn btn-success" type="button" tooltip="Search" ng-click="submit(tdrcovertForm)">
        <i class="fa fa-search"></i>
        Search
       </button>
       <button class="btn btn-info" type="button" tooltip="Reset" ng-click="reset()">
        <i class="fa fa-undo"></i>Reset
       </button>
       <button id="exporttdrcnvrterr" class="btn btn-success text-center" type="submit" ng-if="rowdata.length!=0" tooltip="Save" ng-click="convertTotdr()">
        <i class="fa fa-plus"></i>
        Convert To Tdr
       </button>
       <button class="btn btn-success text-center" type="submit" tooltip="Save" ng-click="convertToSlot()" id="convertslot">
        <i class="fa fa-plus"></i>
        Convert To Slot
       </button>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>
<div class="wrapper-md" ng-if="rowdata.length!=0">
 <div class="panel panel-default panel-default-form">
  <form name="userForm" class="form-horizontal" novalidate>
   <div class="col-sm-12 col-md-12 col-lg-12">
    <br>
   </div>
   <!--   <scrollable-table watch="rowdata"> -->
  <div style="width: 100%;height: 400px;overflow: auto;">
    <table class="table table-striped table-bordered" >
     <thead id="sticky"> 
      <tr>
       <th>CUST</th>
       <th>SLOT</th>
        <th>SUB SLOT</th>
       <th>STACK</th>
       <th>BOOKING REMARKS </th>
       <th>Slot loss</th>
       <th>POL</th>
       <th>POD</th>
       <th>POT</th>
       <th>FPOD</th>
       <th>TEU</th>
       <th>Weight</th>
       <th>M20</th>
       <th>M40</th>
       <th>M45</th>
       <th>D20</th>
       <th>D40</th>
       <th>D45</th>
       <th>R20</th>
       <th>R40</th>
       <th>OOG20</th>
       <th>OOG40</th>
       <th>RI20</th>
       <th>RI40</th>
       <th>MH40</th>
       <th>DH40</th>
       <th>RH40</th>
       <th>DI20</th>
       <th>DI40</th>
       <th>MI20</th>
       <th>MI40</th>
       <th>FLEXI20</th>
              <th>FLEXI40</th>
              <th> IMCO 5.1 / 5.2_20</th>
              <th> IMCO 5.1 / 5.2_40</th>
      
      </tr>
     </thead>
     <tbody>
      <tr ng-repeat="response in rowdata | filter:search">
       <td>{{response.objTdrConvertBean.mlo}}</td>
       <td>{{response.objTdrConvertBean.slotact}}</td>
        <td>{{response.objTdrConvertBean.subslot}}</td>
       <td>{{response.objTdrConvertBean.stack}}</td>
       <td>{{response.objTdrConvertBean.remarks}}</td>
       <td>{{response.objTdrConvertBean.slotLoss}}</td>
       <td>{{response.objTdrConvertBean.pol}}</td>
       <td>{{response.objTdrConvertBean.pod}}</td>
       <td>{{response.objTdrConvertBean.pot}}</td>
       <td>{{response.objTdrConvertBean.fpod}}</td>
       <td>{{response.objTdrConvertBean.teu}}</td>
       <td>{{response.objTdrConvertBean.weight}}</td>
       <td>{{response.objTdrConvertBean.m20}}</td>
       <td>{{response.objTdrConvertBean.m40}}</td>
       <td>{{response.objTdrConvertBean.m45}}</td>
       <td>{{response.objTdrConvertBean.d20}}</td>
       <td>{{response.objTdrConvertBean.d40}}</td>
       <td>{{response.objTdrConvertBean.d45}}</td>
       <td>{{response.objTdrConvertBean.r20}}</td>
       <td>{{response.objTdrConvertBean.r40}}</td>
       <td>{{response.objTdrConvertBean.oog20}}</td>
       <td>{{response.objTdrConvertBean.oog40}}</td>
       <td>{{response.objTdrConvertBean.ri20}}</td>
       <td>{{response.objTdrConvertBean.ri40}}</td>
       <td>{{response.objTdrConvertBean.mh40}}</td>
       <td>{{response.objTdrConvertBean.dh40}}</td>
       <td>{{response.objTdrConvertBean.rh40}}</td>
       <td>{{response.objTdrConvertBean.di20}}</td>
       <td>{{response.objTdrConvertBean.di40}}</td>
       <td>{{response.objTdrConvertBean.mi20}}</td>
       <td>{{response.objTdrConvertBean.mi40}}</td>
        <td>
       {{response.objTdrConvertBean.flexi20}}
       </td>
        <td>
        {{response.objTdrConvertBean.flexi40}}
       </td>
        <td>
        {{response.objTdrConvertBean.imco5120}}
       </td>  <td>
        {{response.objTdrConvertBean.imco5140}}
       </td>
      </tr>
      <tr>
       <td colspan=10 class="text-center">
        <b>Total</b>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'teu'}}</span>
       </td>
         <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'weight'}}</span>
       </td>
       
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'m20'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'m40'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'m45'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'d20'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'d40'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'d45'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'r20'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'r40'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'oog20'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'oog40'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'ri20'}}</span>
       </td>
        <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'ri40'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'mh40'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'dh40'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'rh40'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'di20'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'di40'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'mi20'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'mi40'}}</span>
       </td>
       <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'flexi20'}}</span>
       </td>
        <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'flexi40'}}</span>
       </td>
        <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'imco5120'}}</span>
       </td>  <td colspan=1>
        <span class="tool-tip-span">{{rowdata|sumByKey:'imco5140'}}</span>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
   
   <!--   </scrollable-table> -->
  </form>
  <div class="row ">
   <div class="col-md-12 text-center"></div>
  </div>
 </div>
</div>





 <script type="text/ng-template" id="myModalContent.html">
 <div class="modal-header">
  <button type="button" class="close"  data-dismiss="modal">
  <span aria-hidden="true">&times;</span>
 <span class="sr-only">Close</span>
 </button>
 <h4 class="modal-title" id="myModalLabel">                    
 
 </h4>
 </div>
 <div class="modal-body">
 <form class="form-horizontal" role="form">

  
 <div class="form-group">
  <label  class="col-sm-2 control-label"></label>
 <div class="col-sm-10">
 <h6><label  class="col-sm-12 text-left">This will Overwrite the existing booking Pol->{{portmsg.pol}} Voyage summary for {{portmsg.voyage}} is it ok?</label></h6>
</div>
 </div>
 </form>
</div>
<div class="modal-footer">
<button type="button" class="ngdialog-button ngdialog-button-secondary" ng-click=closeThisDialog("Cancel")>Cancel</button>
		<button type="button" class="ngdialog-button ngdialog-button-primary" ng-click=confirm("OK")>OK</button>
</div>
</div>


    </script>
    
    
     <script type="text/ng-template" id="myOOGSlot.html">
 <div class="modal-header">
  <button type="button" class="close"  data-dismiss="modal">
  <span aria-hidden="true">&times;</span>
 <span class="sr-only">Close</span>
 </button>
 <h4 class="modal-title" id="myModalLabel">                    
 
 </h4>
 </div>
 <div class="modal-body">
 <form class="form-horizontal" role="form">

  
 <div class=" " ng-show="oogslotdiff.length>0">
<div class="form-group">
 <h6 align="center">OOG SLOT LOSS DIFFERENCE IN BOOKING AND TDR</h6>
 <table class="table table-striped table-bordered" >
     <thead>
      <tr>
       <th>CUST</th>
       <th>SLOT</th>
        <th>SUB SLOT</th>
       <th>STACK</th>      
       <th>POL</th>
       <th>POD</th>   
       <th>FPOD</th>
       <th>BOOKING SLOT LOSS </th>
       <th>TDR SLOT LOSS</th>
</tr>
</thead>


 <tbody>
      <tr>
      
        <tr ng-repeat="response in oogslotdiff ">
       <td>{{response.objTdrConvertBean.mlo}}</td>
       <td>{{response.objTdrConvertBean.slotact}}</td>
        <td>{{response.objTdrConvertBean.subslot}}</td>
       <td>{{response.objTdrConvertBean.stack}}</td>       
       <td>{{response.objTdrConvertBean.pol}}</td>
       <td>{{response.objTdrConvertBean.pod}}</td>    
       <td>{{response.objTdrConvertBean.fpod}}</td>
       <td>{{response.objTdrConvertBean.bookSlotLoss}}</td>
       <td>{{response.objTdrConvertBean.slotLoss}}</td>
       
       
</tr>
</tbody>
</table>
</div>
</div>


 </form>
</div>
<div class="modal-footer">
<button type="button" class="ngdialog-button ngdialog-button-secondary" ng-click=closeThisDialog("Cancel")>Cancel</button>

</div>
</div>


    </script>