
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a>Sales And Marketing</a>
    </li>
    <li>
     <a x-ui-sref="app.master.vessel">Customer Service Department</a>
    </li>
    <li>
     <a x-ui-sref="app.master.vessel.master">Booking Request </a>
    </li>
    <li>
     <a x-ui-sref="app.master.vessel.master-add">Add</a>
    </li>
   </ol>
  </div>
  <div class="panel-body">
   <form class="form-horizontal" name="bookingRequestForm" role="form" ng-submit="saveBooking(bookingRequestForm,bookingRequest)" novalidate>
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group form-group-label-left">
        <input type="hidden" name="bookingRequestNo" ng-model="bookingRequest.bookingRequestNo">
        <label class="col-md-4 col-md-offset-1 control-label">Booking Date</label>
        <div class="col-md-7">
         <input type="date" class="form-control input-sm" name="bookReqDt" data-ng-model="bookingRequest.bookReqDt" required>
         <div class="error" ng-show="bookingRequestForm.bookReqDt.$error.required && validated " style="color: red;">Please Select Date</div>
        </div>
       </div>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label">Pol</label>
        <div class="col-md-3 padding-right-0">
         <select class="form-control input-sm" name="pol" ng-model="bookingRequest.pol" name="columnName" data-ng-options="r.portcode as r.portcode for r in polList" required
          ng-change="onChangeport(bookingRequest.pod,bookingRequest.pol)">
          <option value="" selected="selected">Select</option>
         </select>
         <div class="error" ng-show="bookingRequestForm.pol.$error.required && validated " style="color: red;">Please Select Port Of Loading!</div>
        </div>
        <label class="col-md-1 control-label padding-left-0 padding-right-0 text-center">
         <span>Seq</span>
        </label>
        <div class="col-md-3 padding-left-0 text-center">
         <select class="form-control input-sm" ng-model="bookingRequest.polSequence" name="polSequence">
          <option value="" selected="selected">Select</option>
          <option value="1">1</option>
          <option value="2">2</option>
          <option value="3">3</option>
          <option value="4">4</option>
          <option value="5">5</option>
          <option value="6">6</option>
          <option value="7">7</option>
          <option value="8">8</option>
          <option value="9">9</option>
          <option value="10">10</option>
          <option value="11">11</option>
          <option value="12">12</option>
          <option value="13">13</option>
          <option value="14">14</option>
         </select>
        </div>
       </div>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label">Vessel</label>
        <div class="col-md-7">
         <select class="form-control input-sm" ng-model="bookingRequest.vesselId" name="vesselId" required data-ng-options="r.vesselId as r.vesselName for r in vesselList"
          ng-change="onChangeVessel(bookingRequest.vesselId)">
          <option value="" selected="selected">Select</option>
         </select>
         <div class="error" ng-show="bookingRequestForm.vesselId.$error.required && validated " style="color: red;">Please Select Vessel!</div>
        </div>
       </div>
       <div class="form-group form-group-label-left" >
        <label class="col-md-4 col-md-offset-1 control-label">Voyage</label>
        <div class="col-md-7">
         <select class="form-control input-sm" name="voyageNo" ng-model="bookingRequest.voyageNo" data-ng-options="r.voyageNo as r.voyageNo for r in voyageList" ng-change="onChangeVoyage(bookingRequest.voyageNo)">
          <option value="">Select</option>
         </select>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label  text-left">Transhipment</label>
        <div class="col-md-7">
         <select class="form-control input-sm" name="transhipment" ng-model="bookingRequest.transhipment" ng-change="onChangetranshipment(bookingRequest)">
          <option value="">Select</option>
          <option value="1">1</option>
          <option value="2">2</option>
          <option value="3">3</option>
         </select>
        </div>
       </div>
       <div class="form-group form-group-label-left"
        ng-class="{'visibility-visible':bookingRequest.transhipment==1 || bookingRequest.transhipment==2 || bookingRequest.transhipment==3,'visibility-hidden':bookingRequest.transhipment!=1 || bookingRequest.transhipment!=2 || bookingRequest.transhipment!=3}">
        <label class="col-md-4 col-md-offset-1 control-label  text-left"> POT </label>
        <div class="col-md-7">
         <div class="row">
          <div class="col-sm-12 col-md-4 col-lg-4 padding-right-0" required>
           <select class="form-control input-sm" name="pot1" ng-model="bookingRequest.pot1" data-ng-options="r.portcode as r.portcode for r in potList1" ng-change="onChangeport(bookingRequest.pot1,bookingRequest.pol)">
            <option value="" selected="selected">pot1</option>
            <option value="">Select</option>
           </select>
          </div>
          <div class="col-sm-12 col-md-4 col-lg-4 padding-both-side-6" ng-show="bookingRequest.transhipment==2 || bookingRequest.transhipment==3" required>
           <select class="form-control input-sm" name="pot2" ng-model="bookingRequest.pot2" data-ng-options="r.portcode as r.portcode for r in potList2">
            <option value="" selected="selected">pot2</option>
            <option value="">Select</option>
           </select>
          </div>
          <div class="col-sm-12 col-md-4 col-lg-4 padding-left-0" ng-show="bookingRequest.transhipment==3" required>
           <select class="form-control input-sm" name="pot3" ng-model="bookingRequest.pot3" data-ng-options="r.portcode as r.portcode for r in potList3">
            <option value="" selected="selected">pot3</option>
            <option value="">Select</option>
           </select>
          </div>
         </div>
        </div>
        
<!--      <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label  text-left"> Seq</label>
        <div class="col-md-7">
         <select class="form-control input-sm" ng-model="bookingRequest.potSequence" name="potSequence">
          <option value="" selected="selected">Select</option>
          <option value="1">1</option>
          <option value="2">2</option>
          <option value="3">3</option>
          <option value="4">4</option>
          <option value="5">5</option>
          <option value="6">6</option>
          <option value="7">7</option>
          <option value="8">8</option>
          <option value="9">9</option>
          <option value="10">10</option>
          <option value="11">11</option>
          <option value="12">12</option>
          <option value="13">13</option>
          <option value="14">14</option>
         </select>
        </div>
       </div>  -->
       </div>
 
         <div class="form-group form-group-label-left"  ng-show="bookingRequest.transhipment==1 || bookingRequest.transhipment==2 || bookingRequest.transhipment==3" >
        <label class="col-md-4 col-md-offset-1 control-label  text-left" >Seq</label>
        <div class="col-md-7">
      <select class="form-control input-sm" ng-model="bookingRequest.potSequence" name="potSequence">
          <option value="" selected="selected">Select</option>
          <option value="1">1</option>
          <option value="2">2</option>
          <option value="3">3</option>
          <option value="4">4</option>
          <option value="5">5</option>
          <option value="6">6</option>
          <option value="7">7</option>
          <option value="8">8</option>
          <option value="9">9</option>
          <option value="10">10</option>
          <option value="11">11</option>
          <option value="12">12</option>
          <option value="13">13</option>
          <option value="14">14</option>
         </select>
         <div class="error" ng-show="bookingRequestForm.voyageNo.$error.required && validated " style="color: red;">Please Select EX-Voyage!</div>
        </div>
       </div>
       
             <div class="form-group form-group-label-left" ng-show="bookingRequest.transhipment==1 || bookingRequest.transhipment==2 || bookingRequest.transhipment==3">
        <label class="col-md-4 col-md-offset-1 control-label  text-left" >EX-Voyage</label>
        <div class="col-md-7">
         <select class="form-control input-sm" name="exvoyage" ng-model="bookingRequest.exvoyage"  data-ng-options="r.exvoyage as r.exvoyage for r in exvoyageList"  >
          <option value="">Select</option>
         </select>
         <div class="error" ng-show="bookingRequestForm.voyageNo.$error.required && validated " style="color: red;">Please Select EX-Voyage!</div>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label">Slot A/C</label>
        <div class="col-md-7">
         <select class="form-control input-sm" name="slotId" ng-model="bookingRequest.slotId" data-ng-options="r.slotId as r.slotAc for r in slotList" required>
          <option value="" selected="selected">Select</option>
         </select>
         <div class="error" ng-show="bookingRequestForm.slotId.$error.required && validated " style="color: red;">Please Select Slot!</div>
        </div>
       </div>
       <div class="form-group form-group-label-left" ng-show="bookingRequest.transhipment==1 || bookingRequest.transhipment==2 || bookingRequest.transhipment==3" required>
        <label class="col-md-4 col-md-offset-1 control-label">Final POD</label>
        <div class="col-md-7">
         <select class="form-control input-sm" name="fpod" ng-model="bookingRequest.fpod" data-ng-options="r.portcode as r.portcode for r in fpodList">
          <option value="" selected="selected">Select</option>
         </select>
         <!--         <div  class="error" ng-show="bookingRequestForm.sector.$error.required && validated " style="color: red; ">Please
              Select Final Port Of Discharge!</div> -->
        </div>
       </div>
       <div class="form-group form-group-label-left" ng-hide="bookingRequest.transhipment==1 || bookingRequest.transhipment==2 || bookingRequest.transhipment==3">
        <label class="col-md-4 col-md-offset-1 control-label">Pod </label>
        <div class="col-md-3 padding-right-0">
         <select class="form-control input-sm" name="pod" ng-model="bookingRequest.pod" data-ng-options="r.portcode as r.portcode for r in podList" ng-change="onChangeport(bookingRequest.pod,bookingRequest.pol)">
          <option value="" selected="selected">Select</option>
         </select>
        </div>
        <label class="col-md-1 control-label padding-left-0 padding-right-0 text-center">Seq</label>
        <div class="col-md-3 padding-left-0 text-center">
         <select class="form-control input-sm" name="podSequence" ng-model="bookingRequest.podSequence">
          <option value="">Select</option>
          <option value="1">1</option>
          <option value="2">2</option>
          <option value="3">3</option>
          <option value="4">4</option>
          <option value="5">5</option>
          <option value="6">6</option>
          <option value="7">7</option>
          <option value="8">8</option>
          <option value="9">9</option>
          <option value="10">10</option>
          <option value="11">11</option>
          <option value="12">12</option>
          <option value="13">13</option>
          <option value="14">14</option>
         </select>
        </div>
       </div>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label">Service</label>
        <div class="col-md-7">
         <input type="text" class="form-control input-sm" id="sectorId" ng-model="bookingRequest.sectorId" readonly>
        </div>
       </div>
       <div class="form-group">
        <div class="col-md-7">
         <input type="hidden" class="form-control input-sm" id="transhipmentFlag" ng-model="bookingRequest.transhipmentFlag">
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="well book-widget-well">
     <div class="row">
      <div class="col-sm-12 col-md-12 col-lg-12">
       <div id="bookingRequestHandson" class="handsontable"></div>
      </div>
     </div>
     <div class="row">
      <div class="col-sm-6 col-md-6 col-lg-6">
       <button class="btn btn-primary btn-sm" type="button" id="addRow" style="margin-top: 9px;">
        <i class="fa fa-plus"></i>
        Add row
       </button>
       <button class="btn btn-danger btn-sm" type="button" id="deleteRow" style="margin-top: 9px;">
        <i class="fa fa-trash-o"></i>
        Delete Row
       </button>
       <!-- <div class="col-md-1 col-md-offset-8"> -->
      </div>
      <div class="col-sm-3 col-lg-3 col-md-offset-1" style="margin-top: 9px; width: 140px; margin-left: 155px;">
       <label>TOTAL TUES</label>
      </div>
      <div class="col-sm " id="totals" style="margin-top: 9px;">
       <input type="text" class="form-control input-sm" id="totals" ng-model="totals" readonly style="width: 88px;">
       <input type="hidden" id="weight" ng-model="weight" readonly style="width: 88px;">
      </div>
     </div>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button class="btn btn-success btn-sm" type="submit" ng-click="validated=true" ng-if="!bookingRequest.isEdit" type="submit">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button class="btn btn-success btn-sm" type="submit" ng-click="validated=true" ng-if="bookingRequest.isEdit" type="submit">
        <i class="fa fa-save"></i>
        Update
       </button>
       <button class="btn btn-danger btn-sm" type="submit" id="cancel" ng-model="cancel" ng-click="cancel();">
        <i class="fa fa-close"></i>
        Cancel
       </button>
      </div>
     </div>
    </div>
    <div class="row">
   <div class="table-responsive" style="width:359px">
        <table class="table-bordered ">
        <thead>
        <tr>
        <th class="subTable-brs" colspan=2 style="padding-left: 40px; padding-right: 40px"> Capacity Details</th>
        </tr>
        </thead>
        <tbody>
        <tr>
         <td class="padding-left-10 subTable-brs"><b>Vessel Capacity</b></td>
         <td  class="padding-left-10 padding-right-10 subTable-brs" >{{ vesselcapacity}}</td>
        </tr>
        <tr>
         <td class="padding-left-10 subTable-brs"><b>Total Tues</b></td>
         <td class="padding-left-10 padding-right-10 subTable-brs" >{{ totals}}</td>
        </tr>
        <tr>
         <td class="padding-left-10 subTable-brs"><b>Weight</b></td>
         <td  class="padding-left-10 padding-right-10 subTable-brs" >{{weight}}</td>
        </tr>
        </tbody>
       </table>
       </div>
       </div>
   </form>
  </div>
 </div>
</div>
</div>